package com.db.pojo.list;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChapterList {
    private Integer chapterId;
    private Integer courseId;
    private String courseName;
    private String chapterTitle;
    private Integer chapterOrder;
}
