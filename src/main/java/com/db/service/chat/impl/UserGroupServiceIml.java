package com.db.service.chat.impl;

import com.db.mapper.chat.UserGroupMapper;
import com.db.pojo.chat.UserGroup;
import com.db.service.chat.UserGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserGroupServiceIml implements UserGroupService {

    @Autowired
    private UserGroupMapper userGroupMapper;
    @Override
    public Integer insertUserGroup(Integer userId, Integer groupId, String role) {
        UserGroup userGroup=new UserGroup();
        userGroup.setGroupId(groupId);
        userGroup.setUserId(userId);
        userGroup.setRole(role);
        return userGroupMapper.insertUserGroup(userGroup);
    }

    @Override
    public Integer deleteUserGroup(Integer userId, Integer groupId) {
        return userGroupMapper.deleteUserGroup(userId,groupId);
    }

    @Override
    public List<Integer> getGroupsByUserId(Integer userId) {
        return userGroupMapper.getGroupsByUserId(userId);
    }
}
