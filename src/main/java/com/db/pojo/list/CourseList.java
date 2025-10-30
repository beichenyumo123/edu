package com.db.pojo.list;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CourseList {
    private Integer courseId;
    private String courseName;
    private String description;
    private String teacherName;
    private Integer teacherId;
    private String subjectName;
    private Integer subjectId;
    private String thumbnailUrl;

}
