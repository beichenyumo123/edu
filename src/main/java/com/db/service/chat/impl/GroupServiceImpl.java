package com.db.service.chat.impl;

import com.db.mapper.chat.GroupMapper;
import com.db.pojo.chat.Group;
import com.db.service.chat.GroupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Slf4j
@Service
public class GroupServiceImpl implements GroupService {
    @Autowired
    private GroupMapper groupMapper;

    public Integer insertGroup(String groupName,Integer groupMaster)
    {
        Group group=new Group();
        group.setGroupMaster(groupMaster);
        group.setGroupName(groupName);
        if(groupMapper.insertGroup(group)==1)
        {
            return group.getGroupId();
        }

        return 0;
    }

    @Override
    public Integer deleteGroup(Integer groupId) {
        return groupMapper.deleteGroup(groupId);
    }

    @Override
    public Group selectGroupById(Integer groupId) {
        return groupMapper.selectGroupById(groupId);
    }

    @Override
    public List<Group> getGroupsByUserId(Integer userId) {
        List<Group> groups = groupMapper.selectGroupsByUserId(userId);
        log.info("获取用户群组列表[{}]",groups);
        return groups;
    }

}
