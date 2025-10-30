package com.db.utils;

import com.db.pojo.login.LoginParam;
import com.db.pojo.login.VerifyCodeEntity;
import com.db.pojo.main.ChangePasswordParm;
import com.wf.captcha.SpecCaptcha;
import com.wf.captcha.base.Captcha;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.awt.*;
import java.io.IOException;
import java.util.UUID;
@Slf4j
public class VerifyCodeUtils {

    public static VerifyCodeEntity generateVerifyCode(HttpSession session){

        // 创建验证码对象
        Captcha captcha = new SpecCaptcha(130,48,4);
        try {
            captcha.setFont(Captcha.FONT_2);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (FontFormatException e) {
            throw new RuntimeException(e);
        }
        captcha.setCharType(Captcha.TYPE_NUM_AND_UPPER);

        // 生成验证码编号
        String verifyCodeKey = UUID.randomUUID().toString();
        String verifyCode = captcha.text();
        log.info("验证码值：[{}]",verifyCode);
        // 获取验证码图片，构造响应结果
        VerifyCodeEntity verifyCodeEntity = new VerifyCodeEntity(verifyCodeKey, captcha.toBase64(), verifyCode);


        log.info("生成验证码的Session ID：{}，键：{}", session.getId(), verifyCodeKey);

        session.setAttribute(verifyCodeKey, verifyCode);


        return verifyCodeEntity;
    }

    public static boolean verify(ServletRequestAttributes attributes, LoginParam loginParam) {
        // 校验验证码
        // 获取用户输入的验证码
        String actual = loginParam.getVerifyCode();
        // 从Session读取验证码并删除缓存
        HttpSession session = attributes.getRequest().getSession();
        log.info("验证时的Session ID：{}，键：{}", session.getId(), loginParam.getVerifyCodeKey());

        String expect = (String) session.getAttribute(loginParam.getVerifyCodeKey());

        log.info("key：{}", loginParam.getVerifyCodeKey());
        log.info("验证码的key为：{}", loginParam.getVerifyCodeKey());
        log.info("缓存中的验证码为：{}", expect);
        log.info("用户输入的验证码为：{}", actual);

        session.removeAttribute(loginParam.getVerifyCodeKey());

        // 比较用户输入的验证码和缓存中的验证码是否一致，不一致则抛错
        if (!StringUtils.hasText(expect) || !StringUtils.hasText(actual) || !actual.equalsIgnoreCase(expect)) {
            return false;
        }
        return true;
    }


    public static boolean verify(ServletRequestAttributes attributes, ChangePasswordParm param) {
        // 校验验证码
        // 获取用户输入的验证码
        String actual = param.getVerifyCode();
        // 从Session读取验证码并删除缓存
        HttpSession session = attributes.getRequest().getSession();
        log.info("验证时的Session ID：{}，键：{}", session.getId(), param.getVerifyCodeKey());

        String expect = (String) session.getAttribute(param.getVerifyCodeKey());

        log.info("key：{}", param.getVerifyCodeKey());
        log.info("验证码的key为：{}", param.getVerifyCodeKey());
        log.info("缓存中的验证码为：{}", expect);
        log.info("用户输入的验证码为：{}", actual);

        session.removeAttribute(param.getVerifyCodeKey());

        // 比较用户输入的验证码和缓存中的验证码是否一致，不一致则抛错
        if (!StringUtils.hasText(expect) || !StringUtils.hasText(actual) || !actual.equalsIgnoreCase(expect)) {
            return false;
        }
        return true;
    }

}
