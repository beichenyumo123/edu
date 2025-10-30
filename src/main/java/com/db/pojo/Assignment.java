package com.db.pojo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Assignment {
    @ExcelProperty("作业ID")
    @ColumnWidth(20)
    private Integer assignmentId;

    @ExcelProperty("所属课程ID")
    @ColumnWidth(20)
    private Integer courseId;

    @ExcelProperty("标题")
    @ColumnWidth(20)
    private String title;

    @ExcelProperty("作业描述")
    @ColumnWidth(20)
    private String description;

    @ExcelProperty("截止时间")
    @ColumnWidth(20)
    @DateTimeFormat("yyyy-MM-dd")
    private LocalDateTime deadline;

    @ExcelProperty("附件")
    @ColumnWidth(20)
    private String attachmentUrl;

    @ExcelProperty("创建时间")
    @ColumnWidth(20)
    @DateTimeFormat("yyyy-MM-dd")
    private LocalDateTime createdAt;

    @ExcelProperty("是否截至")
    @ColumnWidth(20)
    private Boolean isExpired;
}
