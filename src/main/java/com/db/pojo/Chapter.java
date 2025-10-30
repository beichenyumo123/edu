package com.db.pojo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
public class Chapter {
    @ExcelProperty("章节ID")
    @ColumnWidth(20)
    private Integer chapterId;

    @ExcelProperty("所属课程ID")
    @ColumnWidth(20)
    private Integer courseId;

    @ExcelProperty("章节标题")
    @ColumnWidth(20)
    private String chapterTitle;

    @ExcelProperty("章节顺序")
    @ColumnWidth(20)
    private Integer chapterOrder;
}
