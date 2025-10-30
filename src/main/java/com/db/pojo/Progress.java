package com.db.pojo;

import lombok.Data;

@Data
public class Progress {
    private Integer userId;
    private Integer materialId;
    private Boolean isCompleted;
}
