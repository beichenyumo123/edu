package com.db.service.chat;


import com.db.pojo.chat.Group;

import java.util.List;

public interface GroupService {
    Integer insertGroup(String groupName,Integer groupMaster);
    Integer deleteGroup(Integer groupId);
    Group selectGroupById(Integer groupId);
    List<Group> getGroupsByUserId(Integer userId);
}
