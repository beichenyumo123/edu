package com.db.utils;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.stp.StpUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;


import java.io.IOException;

@Slf4j
@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        log.info("拦截到请求");
        HttpServletRequest httpServletRequest=(HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse=(HttpServletResponse) servletResponse;

        // 1. 放行 OPTIONS 预检请求（关键！）
        if ("OPTIONS".equalsIgnoreCase(httpServletRequest.getMethod())) {
            filterChain.doFilter(httpServletRequest, httpServletResponse);
            return;
        }

        //获取请求路径
        String requestURI=httpServletRequest.getRequestURI();
        if(requestURI.contains("/login") ||requestURI.contains("/register") || requestURI.contains("/capture")  || requestURI.contains("/files/"))
        {
            filterChain.doFilter(httpServletRequest,httpServletResponse);
            return;
        }

        /// 替换拦截器中获取token的部分代码
        String token = null;

        // 1. 先尝试从Sstoken头获取（适配普通HTTP请求）
        String authHeader = httpServletRequest.getHeader("Satoken");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            token = authHeader.substring(7);
        }

        // 2. 若头中没有token，尝试从URL参数获取（适配WebSocket请求）
        if (token == null || token.isEmpty()) {
            token = httpServletRequest.getParameter("token"); // 从?token=xxx中获取
        }

        // 3. 仍无token则拒绝
        if (token == null || token.isEmpty()) {
            log.info("token is empty");
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        try {
            // 3. SaToken 登录校验：若未登录会抛出 NotLoginException
            StpUtil.checkLogin();
            log.info("当前会话已登录，登录ID：{}", StpUtil.getLoginId());

            // 4. 将用户ID设置到请求属性中（供控制器使用，与原有逻辑保持一致）
            // 注意：这里的 LoginId 类型需与你登录时存入的类型一致（如 Integer）
            Integer userId = StpUtil.getLoginIdAsInt();
            httpServletRequest.setAttribute("userId", userId);

        } catch (NotLoginException e) {
            // 4. 未登录处理
            log.info("未登录：{}", e.getMessage());
            httpServletResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        } catch (Exception e) {
            // 其他异常处理
            log.error("认证过程异常：{}", e.getMessage());
            httpServletResponse.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            return;
        }

        // 5. 校验通过，放行请求
        log.info("认证通过，放行请求");
        filterChain.doFilter(httpServletRequest, httpServletResponse);

    }


}



