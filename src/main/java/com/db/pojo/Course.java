package com.db.pojo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Course {
    @ExcelProperty("课程ID")
    @ColumnWidth(20)
    private Integer courseId;

    @ExcelProperty("课程名称")
    @ColumnWidth(20)
    private String courseName;

    @ExcelProperty("课程描述")
    @ColumnWidth(20)
    private String description;

    @ExcelProperty("教师ID")
    @ColumnWidth(20)
    private Integer teacherId;

    @ExcelProperty("所属学科ID")
    @ColumnWidth(20)
    private Integer subjectId;

    @ExcelProperty("封面图链接")
    @ColumnWidth(20)
    private String thumbnailUrl;

    @ExcelProperty("创建时间")
    @ColumnWidth(20)
    @DateTimeFormat("yyyy-MM-dd")
    private LocalDateTime createdAt;

}
