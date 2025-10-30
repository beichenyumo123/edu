package com.db.service.management;

import com.db.pojo.User;

import java.util.List;

public interface UserManagementService {

    //全部用户
    List<User> findAll();
    //按角色
    List<User> findByRole(String role);
    //按用户名
    List<User> findByUsername(String username);
    //按姓名
    List<User> findByName(String name);
    //按邮箱
    User findByEmail(String email);

    User findById(Integer userId);

    //修改用户
    Integer authorizeUser(Integer userId,String role);
    //删除用户
    Integer deleteUser(Integer userId);

    //update
    Integer updateUser(User user);

    Integer insertUser(User user);


}
