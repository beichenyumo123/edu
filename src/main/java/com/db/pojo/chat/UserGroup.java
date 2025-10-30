package com.db.pojo.chat;

import lombok.Data;

import java.sql.Timestamp;

@Data
public class UserGroup {
    private Integer userId;
    private Integer groupId;
    private Timestamp joinedAt;
    private String role;
}
