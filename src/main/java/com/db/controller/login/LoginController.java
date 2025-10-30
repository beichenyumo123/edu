package com.db.controller.login;

import cn.dev33.satoken.annotation.SaIgnore;
import com.db.pojo.login.LoginInfo;
import com.db.pojo.Result;
import com.db.pojo.login.LoginParam;
import com.db.pojo.login.VerifyCodeEntity;
import com.db.service.login.LoginService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@SaIgnore
@RestController
@CrossOrigin(origins = "http://localhost", allowedHeaders = "*") // 仅当前 Controller 允许跨域
@RequestMapping("api/login")
public class LoginController {
    @Autowired
    private LoginService loginService;


    @GetMapping("/verify-code")
    public Result<VerifyCodeEntity> generateVerifyCode()
    {
        return Result.success(loginService.generateVerifyCode());
    }
    @PostMapping("/login")

    public Result<LoginInfo> login(@RequestBody @Validated LoginParam param){


        LoginInfo loginInfo=loginService.pass(param);
        if(loginInfo!=null)
        {
            return Result.success(loginInfo);

        }
        else
        {
            return Result.error("邮箱或者密码错误");
        }
    }

    @PostMapping("/register")
    public Result<LoginInfo> register(@RequestBody @Validated LoginParam param){


        LoginInfo loginInfo=loginService.register(param);
        if(loginInfo!=null)
        {
            return Result.success(loginInfo);

        }
        else
        {
            return Result.error("邮箱或者密码错误");
        }
    }
}
