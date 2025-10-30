package com.db.mapper;

import com.db.pojo.User;

import lombok.Data;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    @Select("SELECT email,username,real_name,role FROM users WHERE user_id=#{userId} " +
            "FOR UPDATE")
    User selectByUserId(Integer userId);

    @Select("SELECT user_id,username,real_name,password_hash FROM users WHERE email=#{email} AND password_hash=#{passwordHash}")
    User findByEmailAndPassword(User user);

    @Select("SELECT user_id,username,real_name,password_hash,role FROM users WHERE email=#{email}")
    User findByEmail(User user);

    @Select("SELECT users.user_id FROM users WHERE email=#{email}")
    Integer findIdByEmail(String email);

    @Insert("INSERT INTO users(users.username,password_hash,email,role) VALUES(#{username},#{passwordHash},#{email},#{role})")
    Integer insertUser(User user);

    Integer updateUser(User user);

    @Delete("DELETE FROM users WHERE user_id=#{userId}")
    Integer deleteUser(Integer userId);

//    @Update("UPDATE users SET password_hash=#{password} WHERE user_id=#{userId}")
//    Integer updatePassword(ChangePasswordParm changePasswordParm);
}
