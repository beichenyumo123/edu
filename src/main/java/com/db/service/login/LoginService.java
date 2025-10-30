package com.db.service.login;

import com.db.pojo.login.LoginInfo;
import com.db.pojo.login.LoginParam;
import com.db.pojo.login.VerifyCodeEntity;
import org.springframework.web.context.request.ServletRequestAttributes;

public interface LoginService {
    LoginInfo pass(LoginParam loginParam);
    LoginInfo register(LoginParam loginParam);


//    boolean verify(ServletRequestAttributes attributes, LoginParam loginParam);
//
      VerifyCodeEntity generateVerifyCode();
}
