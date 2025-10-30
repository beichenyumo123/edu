package com.db.controller.chat;

import com.alibaba.fastjson.JSON;
import com.db.config.JwtConfigurator;
import com.db.pojo.chat.Group;
import com.db.pojo.chat.Message;
import com.db.service.chat.ChatHistoryService;
import com.db.service.chat.GroupService;
import com.db.service.chat.UserGroupService;
import com.db.utils.MessageUtils;
import com.db.utils.SpringContextUtils;
import jakarta.websocket.*;
import jakarta.websocket.server.ServerEndpoint;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@ServerEndpoint(value = "/chat", configurator = JwtConfigurator.class)
@Component
@Slf4j
public class ChatEndpoint {
    // 群聊：群ID -> 成员Session列表
    private static final ConcurrentHashMap<Integer, List<Session>> groupChats = new ConcurrentHashMap<>();

    // 在线用户：用户ID -> Session
    private static final ConcurrentHashMap<Integer, Session> onlineUsers = new ConcurrentHashMap<>();

    // 在线用户信息：用户ID -> 用户名
    private static final Map<Integer, String> onlineUsersName = new ConcurrentHashMap<>();

    // 当前用户ID
    private Integer currentUserId;


    @OnOpen
    public void open(Session session, EndpointConfig config) {
        // 检查认证错误
        String authError = (String) config.getUserProperties().get("authError");
        if (authError != null) {
            log.warn("Authentication failed: {}", authError);
            try {
                session.close(new CloseReason(CloseReason.CloseCodes.VIOLATED_POLICY, authError));
            } catch (IOException e) {
                log.error("Error closing session", e);
            }
            return;
        }

        // 从配置属性中获取用户信息
        this.currentUserId = (Integer) config.getUserProperties().get("userId");
        String username = (String) config.getUserProperties().get("username");
        String realName = (String) config.getUserProperties().get("realName");

        if (currentUserId == null || username == null) {
            log.info("用户信息不完整");
            try {
                session.close(new CloseReason(CloseReason.CloseCodes.VIOLATED_POLICY, "Incomplete user information"));
            } catch (IOException e) {
                log.error("Error closing session", e);
            }
            return;
        }

        List<Integer> groups = getUserGroupService().getGroupsByUserId(currentUserId);
        for (Integer groupId : groups) {
            // 使用 putIfAbsent 来确保线程安全地初始化群组会话列表
            groupChats.putIfAbsent(groupId, Collections.synchronizedList(new ArrayList<>()));
            List<Session> sessions = groupChats.get(groupId);
            // 同步操作会话列表，避免并发问题
            synchronized (sessions) {
                if (!sessions.contains(session)) {
                    sessions.add(session);
                    log.info("用户[{}]加入群组[{}]", username, groupId);
                }
            }
        }
        // 保存用户会话
        onlineUsers.put(currentUserId, session);
        onlineUsersName.put(currentUserId, username);
        session.getUserProperties().put("userId", currentUserId);

        log.info("用户[{}({})]已连接", username, currentUserId);
        broadcastOnlineUserList(); // 广播在线用户列表

    }

    @OnMessage
    public void onMessage(String message) {
        try {
            log.info("收到消息：{}", message);
            Message msg = JSON.parseObject(message, Message.class);

            // 处理群聊命令（创建/加入/退出群聊）
            if (msg.getCommand() != null) {
                handleCommand(msg);
                return;
            }

            // 群聊消息
            if (msg.isGroup()) {
                sendGroupMessage(msg);
            }
            // 私聊消息
            else {
                sendPrivateMessage(msg);
            }
        } catch (Exception e) {
            log.error("消息处理失败", e);
        }
    }

    @OnClose
    public void close(Session session) {
        if (currentUserId == null) return;

        String username = onlineUsersName.get(currentUserId);
        onlineUsers.remove(currentUserId);
        onlineUsersName.remove(currentUserId);
        leaveAllGroups(currentUserId); // 退出所有群聊

        log.info("用户[{}({})]已断开连接", username, currentUserId);
        broadcastOnlineUserList(); // 广播在线用户列表更新
    }

    @OnError
    public void onError(Session session, Throwable error) {
        log.error("WebSocket错误", error);
    }

    /**
     * 处理群聊命令（与Message类的command字段对应）
     */
    private void handleCommand(Message msg) {

        Integer groupId = msg.getTo();

        String username = onlineUsersName.get(currentUserId);

        switch (msg.getCommand()) {
            case "create_group":

                Integer groupMasterId=this.currentUserId;
                String groupName=msg.getMessage();
                try {
                    groupId=getGroupService().insertGroup(groupName,groupMasterId);
                    if(getUserGroupService().insertUserGroup(currentUserId,groupId,"admin")==0)
                    {
                        log.info("加入新创建的群聊时失败");
                        sendMessageToSelf(MessageUtils.getSystemMessage(
                                currentUserId, false, "加入新创建的群聊时失败，请稍后再试" + groupId
                        ));

                        //事务处理

                        return;
                    }

                    List<Session> members = new ArrayList<>();
                    members.add(onlineUsers.get(currentUserId));
                    groupChats.put(groupId, members);
                    // 发送系统消息给创建者（使用配套的工具类方法）

                    sendMessageToSelf(MessageUtils.getSystemMessage(
                            currentUserId, false, "群聊创建成功，群ID：" + groupId + "，群名称：" + groupName
                    ));
                    log.info("用户[{}]创建了群聊[{}]，群聊名称[{}]", username, groupId,groupName);
                } catch (Exception e) {
                    sendMessageToSelf(MessageUtils.getSystemMessage(
                            currentUserId, false, "创建失败，请稍后再试" + groupId
                    ));
                    log.info("新增群聊失败");
                    throw new RuntimeException(e);
                }

                break;

            case "join_group":
                if (groupChats.containsKey(groupId)) {
                    List<Session> members = groupChats.get(groupId);
                    Session currentSession = onlineUsers.get(currentUserId);
                    if (!members.contains(currentSession)) {//如果不在群聊
                        members.add(currentSession);
                        getUserGroupService().insertUserGroup(currentUserId,groupId,"member");

                        // 获取群名称
                        Group group = getGroupService().selectGroupById(groupId);
                        String groupNameT = group != null ? group.getGroupName() : "未知群聊";
                        sendMessageToSelf(MessageUtils.getSystemMessage(
                                currentUserId, false, "已加入群聊：" + groupId + "，群名称：" + groupNameT
                        ));

                        // 通知群内其他成员（使用配套的工具类方法）
                        sendGroupSystemMessage(groupId, username + "加入了群聊");
                    }
                } else {
                    sendMessageToSelf(MessageUtils.getSystemMessage(
                            currentUserId, false, "群聊不存在"
                    ));
                }
                break;

            case "leave_group":
                // 退出群聊
                // 退出群聊
                if (groupChats.containsKey(groupId)) {
                    List<Session> members = groupChats.get(groupId);
                    Session currentSession = onlineUsers.get(currentUserId);
                    if (members.remove(currentSession)) {
                        // 从数据库中删除用户与群聊的关系
                        getUserGroupService().deleteUserGroup(currentUserId, groupId);

                        sendMessageToSelf(MessageUtils.getSystemMessage(currentUserId, false, "已退出群聊：" + groupId));
                        // 通知群内其他成员
                        sendGroupSystemMessage(groupId, username + "退出了群聊");
                        log.info("用户[{}]退出了群聊[{}]", username, groupId);

                        // 如果群聊已空，删除该群聊
                        if (members.isEmpty()) {
                            groupChats.remove(groupId);
                            // 从数据库中删除群聊
                            getGroupService().deleteGroup(groupId);
                            log.info("群聊[{}]已解散（无成员）", groupId);
                        }
                    } else {
                        sendMessageToSelf(MessageUtils.getSystemMessage(currentUserId, false, "不在该群聊中"));
                    }
                } else {
                    sendMessageToSelf(MessageUtils.getSystemMessage(currentUserId, false, "群聊不存在"));
                }
                break;
        }
    }

    /**
     * 发送群系统消息（如成员加入/退出）
     */
    private void sendGroupSystemMessage(Integer groupId, String content) {
        try {
            List<Session> members = new ArrayList<>(groupChats.get(groupId));
            String message = MessageUtils.getSystemMessage(groupId, true, content);

            for (Session session : members) {
                if (session.isOpen()) {
                    session.getBasicRemote().sendText(message);
                }
            }
        } catch (IOException e) {
            log.error("发送群系统消息失败", e);
        }
    }

    /**
     * 发送私聊消息（与MessageUtils和Message类字段匹配）
     */
    private void sendPrivateMessage(Message msg) throws IOException {
        Integer targetUserId = msg.getTo();
        Session targetSession = onlineUsers.get(targetUserId);
        String senderName = onlineUsersName.get(currentUserId);
        log.info("[{}]发送私聊消息给用户[{}]", senderName, targetUserId);

        // 补充消息的发送者信息（防止前端伪造）
        msg.setFrom(currentUserId);
        msg.setFromName(senderName);

        // 设置消息发送时间
        msg.setTime(LocalDateTime.now());

        // 保存聊天记录
        try{
            getChatHistoryService().insertUserChatHistory(msg);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        if (targetSession != null && targetSession.isOpen()) {
            // 直接使用修改后的消息对象，转换为JSON发送

            String messageJson = JSON.toJSONString(msg);
            targetSession.getBasicRemote().sendText(messageJson);
            if(!Objects.equals(targetUserId, currentUserId))
            {
                // 也发送给自己作为确认
                sendMessageToSelf(messageJson);
            }



        } else {
            // 发送系统提示（这里仍然可以使用MessageUtils，因为这是系统生成的消息）
            sendMessageToSelf(MessageUtils.getSystemMessage(
                    currentUserId, false, "用户不在线或不存在"
            ));
        }
    }

    /**
     * 发送群聊消息（与工具类和实体类匹配）
     */
    private void sendGroupMessage(Message msg) throws IOException {
        log.info("群聊消息：[{}]", msg.getMessage());
        Integer groupId = msg.getTo();
        if (groupChats.containsKey(groupId)) {
            List<Session> members = new ArrayList<>(groupChats.get(groupId));
            log.info("群聊会话列表:[{}]", members);
            String senderName = onlineUsersName.get(currentUserId);

            // 补充消息的发送者信息（防止前端伪造）
            msg.setFrom(currentUserId);
            msg.setFromName(senderName);

            // 设置消息发送时间
            msg.setTime(LocalDateTime.now());

            // 确保消息类型正确（如果是前端发送的可能需要调整）
            msg.setType(MessageUtils.TYPE_GROUP);
            msg.setGroup(true);

            // 保存聊天记录
            try{
                getChatHistoryService().insertGroupChatHistory(msg);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            // 转换为JSON字符串
            String messageJson = JSON.toJSONString(msg);
            log.info("处理后的群聊消息：[{}]", messageJson);
            Session currentSession = onlineUsers.get(currentUserId);
            for (Session session : members) {
                if (session.isOpen()&&!Objects.equals(session,currentSession)) {
                    session.getBasicRemote().sendText(messageJson);
                }
            }

            // 也发送给自己作为确认
            sendMessageToSelf(messageJson);
        } else {
            // 发送系统提示（使用MessageUtils生成系统消息）
            sendMessageToSelf(MessageUtils.getSystemMessage(
                    currentUserId, false, "群聊不存在"
            ));
        }
    }

    /**
     * 向当前用户发送消息
     */
    private void sendMessageToSelf(String message) {
        try {
            Session session = onlineUsers.get(currentUserId);
            if (session != null && session.isOpen()) {
                session.getBasicRemote().sendText(message);
            }
        } catch (IOException e) {
            log.error("向自己发送消息失败", e);
        }
    }

    /**
     * 广播在线用户列表
     */
    private void broadcastOnlineUserList() {
        log.info("广播在线用户列表");
        try {
            // 构建在线用户信息（ID和用户名）
            Map<String, String> onlineUsersInfo = onlineUsersName.entrySet().stream()
                    .collect(Collectors.toMap(
                            entry -> String.valueOf(entry.getKey()), // 将 Integer 键转换为 String
                            Map.Entry::getValue
                    ));

            String message = MessageUtils.getOnlineUserListMessage(onlineUsersInfo);

            // 广播给所有在线用户
            for (Session session : onlineUsers.values()) {
                if (session.isOpen()) {
                    session.getBasicRemote().sendText(message);
                }
            }
        } catch (IOException e) {
            log.error("广播在线用户列表失败", e);
        }
    }

    /**
     * 退出所有群聊
     */
    private void leaveAllGroups(Integer userId) {
        Session session = onlineUsers.get(userId);
        if (session == null) return;

        // 遍历所有群聊，移除当前用户
        ArrayList<Integer> groupIds =new ArrayList<Integer>(groupChats.keySet());

        String username = onlineUsersName.get(userId);

        for (Integer groupId : groupIds) {
            List<Session> members = groupChats.get(groupId);
            if (members.remove(session)) {
                log.info("用户[{}]已从群聊[{}]中移除（因断开连接）", username, groupId);
                // 通知群内其他成员
                sendGroupSystemMessage(groupId, username + "已断开连接");

                // 如果群聊已空，删除该群聊
                if (members.isEmpty()) {
                    groupChats.remove(groupId);
                    log.info("群聊[{}]已解散（无成员）", groupId);
                }
            }
        }

    }

    private GroupService getGroupService() {
        return SpringContextUtils.getBean(GroupService.class);
    }

    private UserGroupService getUserGroupService() {
        return SpringContextUtils.getBean(UserGroupService.class);
    }

    private ChatHistoryService getChatHistoryService() {
        return SpringContextUtils.getBean(ChatHistoryService.class);
    }
}
