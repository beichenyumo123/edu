package com.db.pojo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Material {
    @ExcelProperty("资料ID")
    @ColumnWidth(20)
    private Integer materialId;

    @ExcelProperty("所属章节ID")
    @ColumnWidth(20)
    private Integer chapterId;

    @ExcelProperty("资料类型")
    @ColumnWidth(20)
    private String materialType;

    @ExcelProperty("资料标题")
    @ColumnWidth(20)
    private String title;

    @ExcelProperty("链接")
    @ColumnWidth(20)
    private String url;
}
