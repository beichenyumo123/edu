package com.db.controller;

import cn.dev33.satoken.stp.StpUtil;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthDebugController {

    @GetMapping("/check")
    public Map<String, Object> checkAuth(HttpServletRequest request) {
        Map<String, Object> result = new HashMap<>();

        // 检查各种方式获取的token
        result.put("header-token", request.getHeader("token"));
        result.put("authorization-header", request.getHeader("Authorization"));
        result.put("is-login", StpUtil.isLogin());
        result.put("login-id", StpUtil.getLoginIdDefaultNull());
        result.put("token-value", StpUtil.getTokenValue());

        // 检查cookie中的token
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("token".equals(cookie.getName())) {
                    result.put("cookie-token", cookie.getValue());
                    break;
                }
            }
        }

        return result;
    }
}