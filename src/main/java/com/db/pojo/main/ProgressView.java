package com.db.pojo.main;

import lombok.Data;

@Data
public class ProgressView {
    private Integer userId;
    private Boolean isCompleted;
    private Integer materialId;
    private Integer courseId;
    private String courseName;
    private Integer totalMaterials;
    private Integer completedMaterials;
}
