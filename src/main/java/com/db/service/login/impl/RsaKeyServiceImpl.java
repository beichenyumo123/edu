package com.db.service.login.impl;

import com.db.mapper.chat.RsaKeyPairMapper;
import com.db.pojo.login.RsaKeyPair;
import com.db.service.login.RsaKeyService;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class RsaKeyServiceImpl implements RsaKeyService {

    @Autowired
    private RsaKeyPairMapper rsaKeyPairMapper;

    private static int length = 2048;

    // 使用 @PostConstruct 初始化密钥对
    private RsaKeyPair rsaKeyPair;

    @PostConstruct
    public void init() {
        this.rsaKeyPair = loadOrGenerateKeyPair();
    }

    // 提供获取密钥对的方法
    public RsaKeyPair getRsaKeyPair() {
        return rsaKeyPair;
    }

    // 加载或生成密钥对
    private RsaKeyPair loadOrGenerateKeyPair() {
        RsaKeyPair keyPair = rsaKeyPairMapper.findKeyPair(2); // 使用固定的ID，比如1
        if (keyPair == null) {
            keyPair = generateAndSaveKeyPair();
        }
        return keyPair;
    }

    // 生成并保存密钥对
    private RsaKeyPair generateAndSaveKeyPair() {
        try {
            KeyPair keyPair = generateKeyPair();
            RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
            RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();

            // 将公钥转换为PEM格式字符串
            String publicKeyPEM = "-----BEGIN PUBLIC KEY-----\n" +
                    Base64.getEncoder().encodeToString(publicKey.getEncoded()) +
                    "\n-----END PUBLIC KEY-----";

            // 将私钥转换为PEM格式字符串
            String privateKeyPEM = "-----BEGIN PRIVATE KEY-----\n" +
                    Base64.getEncoder().encodeToString(privateKey.getEncoded()) +
                    "\n-----END PRIVATE KEY-----";

            RsaKeyPair newKeyPair = new RsaKeyPair(publicKeyPEM, privateKeyPEM, length);
            rsaKeyPairMapper.insertKeyPair(newKeyPair);

            return newKeyPair;
        } catch (Exception e) {
            log.error("生成密钥对失败", e);
            return null;
        }
    }

    @Override
    @Transactional
    public Map<String, Object> getPublicKey() {
        try {
            String publicKeyPEM = rsaKeyPair.getPublicKey();

            // 构建返回数据
            Map<String, Object> data = new HashMap<>();
            data.put("publicKey", publicKeyPEM);
            data.put("keySize", length);
            data.put("algorithm", "RSA");

            return data;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 生成RSA密钥对
     */
    private static KeyPair generateKeyPair() throws NoSuchAlgorithmException {
        // 实例化密钥生成器
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
        // 设置密钥长度(2048位)
        keyPairGenerator.initialize(length);
        // 生成密钥对
        return keyPairGenerator.generateKeyPair();
    }
}