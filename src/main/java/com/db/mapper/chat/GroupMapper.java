package com.db.mapper.chat;

import com.db.pojo.chat.Group;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface GroupMapper {
    @Insert("INSERT INTO chatgroup(group_name, group_master) VALUES (#{groupName},#{groupMaster})")
    @Options(useGeneratedKeys = true, keyProperty = "groupId", keyColumn = "group_id")
    Integer insertGroup(Group group);


    @Delete("DELETE FROM chatgroup WHERE group_id=#{groupId}")
    Integer deleteGroup(Integer groupId);

    @Select("SELECT * FROM chatgroup WHERE group_id = #{groupId} ")
    Group selectGroupById(Integer groupId);

    @Select("SELECT g.* FROM chatgroup g " +
            "JOIN userchatgroup ug ON g.group_id = ug.group_id " +
            "WHERE ug.user_id = #{userId}")
    List<Group> selectGroupsByUserId(Integer userId);
}
