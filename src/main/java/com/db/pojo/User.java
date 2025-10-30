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
public class User {
    @ExcelProperty("用户ID")
    @ColumnWidth(20)
    private Integer userId;

    @ExcelProperty("用户名")
    @ColumnWidth(20)
    private String username;

    @ExcelProperty("密码")
    @ColumnWidth(20)
    private String passwordHash;

    @ExcelProperty("真名")
    @ColumnWidth(20)
    private String realName;

    @ExcelProperty("邮箱")
    @ColumnWidth(20)
    private String email;

    @ExcelProperty("角色")
    @ColumnWidth(20)
    private String role;

    @ExcelProperty("创建时间")
    @ColumnWidth(20)
    @DateTimeFormat("yyyy-MM-dd")
    private LocalDateTime createdAt;

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", userName='" + username + '\'' +
                ", passwordHash='" + passwordHash + '\'' +
                ", realName='" + realName + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", createTime=" + createdAt +
                '}';
    }
}
