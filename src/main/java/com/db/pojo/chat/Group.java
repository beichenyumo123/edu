package com.db.pojo.chat;

import lombok.Data;

import java.sql.Timestamp;

@Data
public class Group {
    private Integer groupId;
    private String groupName;
    private Integer groupMaster;
    private Timestamp createdAt;
}
