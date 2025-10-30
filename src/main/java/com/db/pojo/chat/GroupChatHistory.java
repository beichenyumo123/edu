package com.db.pojo.chat;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GroupChatHistory {
    private Integer id;
    private Integer groupId;
    private Integer fromUserId;
    private String fromUserName;
    private String message;
    private LocalDateTime sendTime;
    private String messageType;
}
