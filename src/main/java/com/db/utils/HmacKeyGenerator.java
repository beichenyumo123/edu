package com.db.utils;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.util.Base64;

public class HmacKeyGenerator {

    /**
     * 生成HMAC-SHA256密钥
     * @return Base64编码的密钥字符串
     */
    public static String generateHmac256Key() {
        try {
            // 实例化HMAC-SHA256密钥生成器
            KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256");

            // 生成密钥（256位）
            SecretKey secretKey = keyGenerator.generateKey();

            // 转换为Base64编码的字符串，便于配置存储
            return Base64.getEncoder().encodeToString(secretKey.getEncoded());
        } catch (Exception e) {
            throw new RuntimeException("生成HMAC密钥失败", e);
        }
    }

    public static void main(String[] args) {
        // 生成并打印密钥，用于配置到application.yml
        String hmacKey = generateHmac256Key();
        System.out.println("生成的HMAC密钥: " + hmacKey);
    }
}