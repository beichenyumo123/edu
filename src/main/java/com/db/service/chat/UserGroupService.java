package com.db.service.chat;



import java.util.List;

public interface UserGroupService {
   Integer insertUserGroup(Integer userId,Integer groupId,String role);
   Integer deleteUserGroup(Integer userId,Integer groupId);

   List<Integer> getGroupsByUserId(Integer userId);
}
