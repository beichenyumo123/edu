package com.db.pojo.chat;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserChatHistory {
    private Integer id;
    private Integer fromUserId;
    private Integer toUserId;
    private String message;
    private LocalDateTime sendTime;
    private String messageType;
}
