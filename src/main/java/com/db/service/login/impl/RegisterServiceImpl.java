package com.db.service.login.impl;


import com.db.mapper.UserMapper;
import com.db.pojo.login.RegisterParam;
import com.db.service.login.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegisterServiceImpl implements RegisterService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public Boolean register(RegisterParam registerParam) {
        return null;
    }
//    @Override
//    public Boolean register(RegisterParam registerParam) {
//
//
//
//
//
//
//        if(userMapper.findIdByEmail(email)!=null)
//        {
//            return false;
//        }
//        User user=new User();
//        user.setEmail(email);
//        user.setPasswordHash(password);
//        if(userMapper.insertUser(user)!=0)
//        {
//            return true;
//        }
//        else
//        {
//            return false;
//        }
//    }

}
