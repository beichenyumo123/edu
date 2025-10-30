package com.db.pojo.chat;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Map;

/**
 * 消息实体类，用于WebSocket传输的消息封装
 * 与MessageUtils、ChatEndpoint完全配套
 */
@Data
public class Message implements Serializable {
    private Integer id; // 消息的唯一标识
    private String type; // 消息类型（对应MessageUtils中的常量）
    private Integer from; // 发送者ID（用户ID）
    private String fromName; // 发送者用户名
    private Integer to; // 接收者ID（用户ID或群ID）
    private String message; // 消息内容
    private boolean isGroup; // 是否为群聊消息
    private String command; // 命令（用于群聊操作：create_group/join_group/leave_group）
    private Map<String, String> onlineUsers; // 在线用户列表（仅用于在线用户通知消息）
    @JSONField(format = "yyyy-MM-dd HH:mm:ss") // 序列化为字符串格式
    private LocalDateTime time; // 发送时间
}
