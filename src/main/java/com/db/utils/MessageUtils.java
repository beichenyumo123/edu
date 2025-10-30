package com.db.utils;

import com.alibaba.fastjson.JSON;
import com.db.pojo.chat.Message;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 消息工具类，与Message实体类、ChatEndpoint完全配套
 */
@Slf4j
public class MessageUtils {
    // 消息类型常量（与Message类的type字段对应）
    public static final String TYPE_SYSTEM = "system";          // 系统消息
    public static final String TYPE_USER = "user";              // 私聊消息
    public static final String TYPE_GROUP = "group";            // 群聊消息
    public static final String TYPE_ONLINE_USER_LIST = "online";// 在线用户列表

    /**
     * 构建私聊消息（与Message类字段对应）
     */
    public static String getMessage(boolean isSystem, Integer from, String fromName, Integer to, String content) {
        Message message = new Message();
        message.setType(isSystem ? TYPE_SYSTEM : TYPE_USER);
        message.setFrom(from);
        message.setFromName(fromName);
        message.setTo(to);
        message.setMessage(content);
        message.setGroup(false); // 私聊消息

        message.setTime(LocalDateTime.now()); // 设置当前时间

        String contentR = JSON.toJSONString(message);
        log.info("私聊消息：{}", contentR);
        return contentR;
    }

    /**
     * 构建群聊消息（与Message类字段对应）
     */
    public static String getGroupMessage(Integer groupId, Integer from, String fromName, String content) {
        Message message = new Message();
        message.setType(TYPE_GROUP);
        message.setFrom(from);
        message.setFromName(fromName);
        message.setTo(groupId); // to字段存储群ID
        message.setMessage(content);
        message.setGroup(true); // 群聊消息

        message.setTime(LocalDateTime.now()); // 设置当前时间

        String contentR = JSON.toJSONString(message);
        log.info("群聊消息：{}", contentR);
        return contentR;

    }

    /**
     * 构建系统消息（与Message类字段对应）
     */
    public static String getSystemMessage(Integer to, boolean isGroup, String content) {
        Message message = new Message();
        message.setType(TYPE_SYSTEM);
        message.setTo(to); // 可为用户ID或群ID
        message.setMessage(content);
        message.setGroup(isGroup); // 标记是否为群聊系统消息

        message.setTime(LocalDateTime.now()); // 设置当前时间

        String contentR = JSON.toJSONString(message);
        log.info("系统消息：{}", contentR);
        return contentR;
    }

    /**
     * 构建在线用户列表消息（与Message类字段对应）
     */
    public static String getOnlineUserListMessage(Map<String, String> onlineUsers) {
        Message message = new Message();
        message.setType(TYPE_ONLINE_USER_LIST);
        message.setOnlineUsers(onlineUsers); // 填充在线用户列表
        message.setGroup(false);
        String content=JSON.toJSONString(message);
        log.info("在线用户列表消息：{}", content);
        return content;
    }
}
