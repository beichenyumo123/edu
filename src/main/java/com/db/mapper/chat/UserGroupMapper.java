package com.db.mapper.chat;

import com.db.pojo.chat.UserGroup;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserGroupMapper {

    @Select("SELECT userchatgroup.group_id FROM userchatgroup WHERE user_id=#{userId}")
    List<Integer> getGroupsByUserId(Integer userId);

    @Insert("INSERT INTO userchatgroup(user_id, group_id,role) VALUES (#{userId},#{groupId},#{role})")
    Integer insertUserGroup(UserGroup userGroup);

    @Delete("DELETE FROM userchatgroup WHERE group_id=#{groupId} AND user_id=#{userId}")
    Integer deleteUserGroup(Integer userId,Integer groupId);
}
