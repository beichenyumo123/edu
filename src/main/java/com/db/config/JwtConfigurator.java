package com.db.config;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.convert.Convert;
import jakarta.websocket.HandshakeResponse;
import jakarta.websocket.server.HandshakeRequest;
import jakarta.websocket.server.ServerEndpointConfig;
import jakarta.websocket.server.ServerEndpointConfig.Configurator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Configuration
public class JwtConfigurator extends Configurator {

    @Override
    public void modifyHandshake(ServerEndpointConfig config,
                                HandshakeRequest request,
                                HandshakeResponse response) {
        // 从查询参数中获取token
        Map<String, String> queryParams = parseQueryString(request.getQueryString());
        String token = queryParams.get("token");

        // 新增：打印提取到的token（脱敏处理）
        if (token != null) {
            String maskedToken = token.length() > 20
                    ? token.substring(0, 20) + "..." + token.substring(token.length() - 20)
                    : token;
            log.info("从查询参数提取到的token（部分）: {}", maskedToken);
        } else {
            log.info("从查询参数提取到的token为null");
        }

        if (token != null && !token.isEmpty()) {
            try {
                // 1. 获取原始值（可能是NumberWithFormat类型）
                Object userIdObj = StpUtil.getExtra("userId");
                Object usernameObj = StpUtil.getExtra("username");
                Object realNameObj = StpUtil.getExtra("realName");

                // 2. 安全转换类型（使用Hutool的Convert工具）
                Integer userId = Convert.toInt(userIdObj, -1); // 转换失败时返回默认值-1
                String username = Convert.toStr(usernameObj, "unknown"); // 转换失败时返回默认值unknown
                String realName = Convert.toStr(realNameObj, "未知用户"); // 转换失败时返回默认值

                log.info("[用户信息]：{}，{}，{}", userId, username, realName);

                config.getUserProperties().put("userId",userId); // 用-1作为无效用户ID的默认值

                config.getUserProperties().put("username",username); // 用unknown作为默认用户名

                config.getUserProperties().put("realName",realName); // 用未知用户作为默认真实姓名


                log.info("解析完成");

            } catch (Exception e) {
                //打印完整异常堆栈（方便定位解析失败原因）
                log.warn("解析失败", e); // 注意这里去掉了e.getMessage()，直接打印异常
                config.getUserProperties().put("authError", "Invalid token: " + (e.getMessage() != null ? e.getMessage() : "unknown error"));
            }
        } else {
            config.getUserProperties().put("authError", "No token provided");
        }
    }

    // 在ChatEndpoint中完善查询参数解析方法
    private Map<String, String> parseQueryString(String queryString) {
        Map<String, String> params = new HashMap<>();
        if (queryString == null || queryString.isEmpty()) {
            return params;
        }

        // 分割查询字符串（处理&符号）
        String[] pairs = queryString.split("&");
        for (String pair : pairs) {
            // 分割键值对（处理=符号）
            String[] keyValue = pair.split("=", 2); // 限制分割为2部分，避免值中包含=
            if (keyValue.length == 2) {
                String key = keyValue[0];
                String value;
                try {
                    // 解码URL编码的参数值（对应前端的encodeURIComponent）
                    value = URLDecoder.decode(keyValue[1], StandardCharsets.UTF_8.name());
                } catch (UnsupportedEncodingException e) {
                    value = keyValue[1]; // 解码失败时使用原始值
                }
                params.put(key, value);
            }
        }
        return params;
    }
}