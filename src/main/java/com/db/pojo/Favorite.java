package com.db.pojo;

import lombok.Data;

import java.sql.Timestamp;

@Data
public class Favorite {
    private Integer userId;
    private Integer courseId;
    private Timestamp favoritedAt;
}
