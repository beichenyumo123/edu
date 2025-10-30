package com.db;


import com.db.controller.login.RsaKeyController;
import com.db.pojo.Result;
import com.db.service.login.RsaKeyService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

import static com.db.utils.RsaUtils.rsaDecrypt;

@SpringBootTest
@Slf4j
public class RsaKeyTest {

    @Autowired
    RsaKeyController rsaKeyController;
    @Autowired
    private RsaKeyService rsaKeyService;
    @Test
    public void testGet()
    {
        System.out.println(rsaKeyController.getPublicKey());
    }

    @Test
    public void testKeyPair() {
        try {
            String testData = "Test123";

            // 加密
            String encrypted = rsaEncrypt(testData, rsaKeyService.getRsaKeyPair().getPublicKey());
            log.info("加密结果: {}", encrypted);

            // 解密
            String decrypted = rsaDecrypt(encrypted, rsaKeyService.getRsaKeyPair().getPrivateKey());
            log.info("解密结果: {}", decrypted);

            // 验证
            if (testData.equals(decrypted)) {
                log.info("密钥对测试成功!");
            } else {
                log.error("密钥对测试失败! 期望: {}, 实际: {}", testData, decrypted);
            }
        } catch (Exception e) {
            log.error("密钥对测试异常: {}", e.getMessage(), e);
        }
    }
    // RSA 加密方法（用于测试）
    public static String rsaEncrypt(String plainText, String publicKeyPEM) throws Exception {
        // 从PEM格式字符串中提取公钥
        String publicKeyContent = publicKeyPEM.replace("-----BEGIN PUBLIC KEY-----", "")
                .replace("-----END PUBLIC KEY-----", "")
                .replaceAll("\\s", "");

        byte[] publicKeyBytes = Base64.getDecoder().decode(publicKeyContent);
        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(publicKeyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        PublicKey publicKey = keyFactory.generatePublic(keySpec);

        // 加密
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] encryptedBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));

        return Base64.getEncoder().encodeToString(encryptedBytes);
    }
}
