package com.db.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PermissionMapper {
    @Select("SELECT role FROM users WHERE user_id=#{userId}")
    List<String> getRoleList(Integer userId);
    @Select("SELECT permission_code FROM role_permissions WHERE role=#{role}")
    List<String> getPermissionList(String role);
}
