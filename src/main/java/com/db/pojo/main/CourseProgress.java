package com.db.pojo.main;

import lombok.Data;

@Data
public class CourseProgress {
    private Integer userId;
    private Integer courseId;
    private String courseName;
    private Integer totalMaterials;
    private Integer completedMaterials;
}
