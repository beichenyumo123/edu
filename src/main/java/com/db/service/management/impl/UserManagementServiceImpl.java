package com.db.service.management.impl;

import com.db.mapper.management.UserManagementMapper;
import com.db.pojo.User;
import com.db.service.management.UserManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserManagementServiceImpl implements UserManagementService {

    @Autowired
    private UserManagementMapper userMapper;
    @Override
    public List<User> findAll() {

        return userMapper.findAll();
    }

    @Override
    public List<User> findByRole(String role) {
        return userMapper.findByRole(role);
    }

    @Override
    public List<User> findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public List<User> findByName(String name) {
        return userMapper.findByName(name);
    }

    @Override
    public User findByEmail(String email) {
        return userMapper.findByEmail(email);
    }

    @Override
    public User findById(Integer userId) {
        return userMapper.findById(userId);
    }

    @Override
    public Integer authorizeUser(Integer userId,String role) {

        return userMapper.authorizeUser(role,userId);
    }

    @Override
    public Integer deleteUser(Integer userId) {

       return userMapper.deleteById(userId);

    }

    @Override
    public Integer updateUser(User user)
    {
        return userMapper.updateUser(user);
    }

    @Override
    public Integer insertUser(User user)
    {
        return userMapper.insertUser(user);
    }

}
