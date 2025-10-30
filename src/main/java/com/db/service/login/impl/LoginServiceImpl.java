package com.db.service.login.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.stp.parameter.SaLoginParameter;
import com.db.mapper.UserMapper;
import com.db.pojo.User;
import com.db.pojo.login.LoginInfo;
import com.db.pojo.login.LoginParam;
import com.db.pojo.login.VerifyCodeEntity;
import com.db.service.login.LoginService;
import com.db.service.login.RsaKeyService;
import com.db.utils.RsaUtils;
import com.db.utils.VerifyCodeUtils;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;


import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class LoginServiceImpl implements LoginService {
    private final ScheduledExecutorService scheduledExecutorService;
    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public LoginServiceImpl(ScheduledExecutorService scheduledExecutorService) {
        this.scheduledExecutorService = scheduledExecutorService;
    }

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private RsaKeyService rsaKeyService;
    @Override
    public LoginInfo pass(LoginParam loginParam) {

        log.info("用户登录：{}", loginParam);

        if(!VerifyCodeUtils.verify((ServletRequestAttributes) RequestContextHolder.getRequestAttributes(),loginParam))
        {
            return null;
        }

        // 校验用户名和密码，校验成功后生成token返回给前端
        User temp=new User();
        temp.setEmail(loginParam.getEmail());


        String tempPassword;
        //解密密码
        try {
            tempPassword=RsaUtils.rsaDecrypt(loginParam.getPassword(),
                    rsaKeyService.getRsaKeyPair().getPrivateKey());
            log.info("解密后的密码：[{}]",tempPassword);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        temp.setPasswordHash(tempPassword);

        User user = userMapper.findByEmail(temp);

        if(user != null && this.compare(temp.getPasswordHash(),user.getPasswordHash()))
        {


            // 使用Sa-Token进行登录
            StpUtil.login(user.getUserId(),new SaLoginParameter()
                    .setExtra("userId",user.getUserId())
                    .setExtra("username",user.getUsername())
                    .setExtra("realName",user.getRealName())
                    .setExtra("role",user.getRole()));

            String token=StpUtil.getTokenValue();
            log.info("Token:[{}]",StpUtil.getTokenInfo());
            log.info("Session:[{}]",StpUtil.getTokenSession());

            log.info("登录!!!");

            return new LoginInfo(user.getUserId(),user.getUsername(),user.getRealName(),token);
        }
        if(user!=null)
        {
            log.info("密码不匹配：\n原始密码：[{}]\n期望密码：[{}]",tempPassword,user.getPasswordHash());
        }

        return null;
    }

    private boolean compare(String inputPassword,String actualPassword)
    {
        try {
            return encoder.matches(inputPassword, actualPassword);
        } catch (Exception e) {
            log.error("BCrypt解析失败：{}", e.getMessage());
            return false;
        }
    }

    @Override
    @Transactional
    public LoginInfo register(LoginParam loginParam) {

        log.info("用户注册：{}", loginParam);
        try {
            log.info("解密后的密码为：[{}]", RsaUtils.rsaDecrypt(loginParam.getPassword(),
                    rsaKeyService.getRsaKeyPair().getPrivateKey()));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        // 校验验证码
        if(!VerifyCodeUtils.verify((ServletRequestAttributes) RequestContextHolder.getRequestAttributes(),loginParam))
        {
            return null;
        }

        if(userMapper.findIdByEmail(loginParam.getEmail())!=null)
        {
            return null;
        }


        User user=new User();
        user.setEmail(loginParam.getEmail());

        try {
            user.setPasswordHash(encoder.encode(RsaUtils.rsaDecrypt(loginParam.getPassword(),
                    rsaKeyService.getRsaKeyPair().getPrivateKey()))); // 加密密码
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        user.setUsername("User" + (int)Math.ceil(Math.random() * 1000));
        user.setRole("student");

        if(userMapper.insertUser(user)==0)
        {
            log.info("用户注册失败，用户邮箱为：{}", loginParam.getEmail());
            return null;
        }

        User userTemp = userMapper.findByEmailAndPassword(user);

        log.info("用户注册成功，用户ID为：{}", userTemp.getUserId());

        if(userTemp!=null)
        {


            // 使用Sa-Token进行登录
            StpUtil.login(user.getUserId(),new SaLoginParameter()
                    .setExtra("userId",user.getUserId())
                    .setExtra("username",user.getUsername())
                    .setExtra("realName",user.getRealName())
                    .setExtra("role",user.getRole()));

            String token=StpUtil.getTokenValue();
            return new LoginInfo(userTemp.getUserId(),userTemp.getUsername(),userTemp.getRealName(),token);
        }

        return null;
    }

    @Override
    public VerifyCodeEntity generateVerifyCode() {
        // 存入session，设置120s过期
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpSession session = attributes.getRequest().getSession();

        VerifyCodeEntity verifyCodeEntity=VerifyCodeUtils.generateVerifyCode(session);
        // 超时后删除验证码缓存
        scheduledExecutorService.schedule(() -> {
            session.removeAttribute(verifyCodeEntity.getKey());
        }, 120, TimeUnit.SECONDS);

        return verifyCodeEntity;
    }

}
