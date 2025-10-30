package com.db.pojo.main;

import lombok.Data;

@Data
public class CourseDetailView {
    private Integer courseId;
    private String description;
    private String subjectName;
    private Integer chapterId;
    private Integer chapterOrder;
    private String chapterTitle;

}
