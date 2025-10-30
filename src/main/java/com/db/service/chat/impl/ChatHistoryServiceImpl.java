package com.db.service.chat.impl;

import com.db.mapper.chat.ChatHistoryMapper;
import com.db.pojo.chat.GroupChatHistory;
import com.db.pojo.chat.Message;
import com.db.pojo.chat.UserChatHistory;
import com.db.service.chat.ChatHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatHistoryServiceImpl implements ChatHistoryService {

    @Autowired
    private ChatHistoryMapper chatHistoryMapper;

    @Override
    public List<UserChatHistory> getUserChatHistory(Integer fromUserId, Integer toUserId) {
        return chatHistoryMapper.getUserChatHistory(fromUserId, toUserId);
    }

    @Override
    public List<GroupChatHistory> getGroupChatHistory(Integer groupId) {
        return chatHistoryMapper.getGroupChatHistory(groupId);
    }

    @Override
    public void insertUserChatHistory(Message message) {
        chatHistoryMapper.insertUserChatHistory(message);
    }

    @Override
    public void insertGroupChatHistory(Message message) {
        chatHistoryMapper.insertGroupChatHistory(message);
    }
}
