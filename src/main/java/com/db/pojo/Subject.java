package com.db.pojo;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Subject {
    @ExcelProperty("学科ID")
    @ColumnWidth(20)
    private Integer subjectId;

    @ExcelProperty("学科名称")
    @ColumnWidth(20)
    private String subjectName;

    @Override
    public String toString(){
        return subjectId+":"+subjectName;
    }
}
