package com.db.service.main.impl;

import com.db.mapper.ApplicationMapper;
import com.db.mapper.UserMapper;
import com.db.pojo.User;
import com.db.pojo.main.Application;
import com.db.pojo.main.ChangePasswordParm;
import com.db.service.login.RsaKeyService;
import com.db.service.main.PersonCenterService;
import com.db.utils.RsaUtils;
import com.db.utils.VerifyCodeUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.LocalDateTime;
@Slf4j
@Service
public class PersonCenterServiceImpl implements PersonCenterService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private ApplicationMapper applicationMapper;
    @Autowired
    private RsaKeyService rsaKeyService;

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public User selectByUserId(Integer userId) {
        return userMapper.selectByUserId(userId);
    }

    @Override
    @Transactional
    public User updateUserInformation(User user) {

        try{
            this.selectByUserId(user.getUserId());
            log.info("加锁");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        if(userMapper.updateUser(user)==1)
        {
            return this.selectByUserId(user.getUserId());
        }
        throw new RuntimeException();

    }

    @Override
    public Integer applyForTeacher(Integer userId) {
        Application application=new Application();
        application.setApplicantId(userId);
        application.setIsHandled(false);
        application.setApplyTime(LocalDateTime.now());
        return applicationMapper.apply(application);
    }

    @Override
    public Integer updatePassword(ChangePasswordParm changePasswordParm) {
        //验证码
        if(!VerifyCodeUtils.verify((ServletRequestAttributes) RequestContextHolder.getRequestAttributes(),changePasswordParm))
        {
            return null;
        }
        //解密新密码,加密新密码
        User user=new User();
        user.setUserId(changePasswordParm.getUserId());
        try {
            user.setPasswordHash(encoder.encode(RsaUtils.rsaDecrypt(changePasswordParm.getPassword(),
                    rsaKeyService.getRsaKeyPair().getPrivateKey()))); // 加密密码
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


        return userMapper.updateUser(user);
    }

    @Override
    public Integer deleteUser(Integer userId) {

            return userMapper.deleteUser(userId);

    }
}
