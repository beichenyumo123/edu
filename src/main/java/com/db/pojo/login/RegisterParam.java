package com.db.pojo.login;

import lombok.Data;

@Data
public class RegisterParam {
    private String email;
    private String password;
    private String verifyCodeKey;
    private String verifyCode;
}
