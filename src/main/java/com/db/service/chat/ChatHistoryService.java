package com.db.service.chat;


import com.db.pojo.chat.GroupChatHistory;
import com.db.pojo.chat.Message;
import com.db.pojo.chat.UserChatHistory;


import java.util.List;

public interface ChatHistoryService {

    List<UserChatHistory> getUserChatHistory(Integer fromUserId,Integer toUserId);

    List<GroupChatHistory> getGroupChatHistory(Integer groupId);

    void insertUserChatHistory(Message message);

    void insertGroupChatHistory(Message message);
}
