package com.db.mapper.management;

import com.db.pojo.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserManagementMapper {

    @Select("SELECT * FROM users WHERE user_id=#{userId}")
    User findById(Integer userId);

    //全部用户
    @Select("select * from users")
    List<User> findAll();

    //按角色筛选
    @Select("SELECT * FROM users WHERE role=#{role}")
    List<User> findByRole(String role);
    //按用户名
    @Select("SELECT * FROM users where username LIKE CONCAT(#{username},'%') ")
    List<User> findByUsername(String username);

    //按姓名
    @Select("SELECT * FROM users where real_name LIKE CONCAT(#{name},'%')")
    List<User> findByName(String name);

    //按邮箱
    @Select("select * from users where email=#{email}")
    User findByEmail(String email);


    @Select("SELECT u.* FROM users u")
    List<User> list();



    @Insert("insert into users(users.username,users.real_name,email,role,password_hash) " +
            "values(#{username},#{realName},#{email},#{role},#{passwordHash})")
    Integer insertUser(User user);

    @Delete("delete FROM users WHERE user_id=#{id}")
    Integer deleteById(Integer id);

    Integer updateUser(User user);


    @Update("update users set username=#{username} where user_id=#{userId}")
    Integer update(String username,Integer userId);

    @Update("UPDATE users set role=#{role} WHERE user_id=#{userId}")
    Integer authorizeUser(String role,Integer userId);



}
