package com.db.pojo.main;

import lombok.Data;

@Data
public class ChangePasswordParm {
    private Integer userId;
    private String password;

    private String verifyCodeKey;
    private String verifyCode;
}
