package com.db.mapper.chat;

import com.db.pojo.chat.GroupChatHistory;
import com.db.pojo.chat.Message;
import com.db.pojo.chat.UserChatHistory;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ChatHistoryMapper {

    @Select("SELECT * FROM user_chat_history " +
            "WHERE (from_user_id = #{fromUserId} AND to_user_id = #{toUserId}) " +
            "OR (from_user_id = #{toUserId} AND to_user_id = #{fromUserId}) " +
            "ORDER BY send_time")
    List<UserChatHistory> getUserChatHistory(Integer fromUserId, Integer toUserId);


    @Select("SELECT * FROM group_chat_history WHERE group_id=#{groupId} " +
            "ORDER BY send_time")
    List<GroupChatHistory> getGroupChatHistory(Integer groupId);

    @Insert("INSERT INTO user_chat_history(from_user_id, to_user_id, message, send_time,message_type) VALUES " +
            "(#{from},#{to},#{message},#{time},'text')")
    void insertUserChatHistory(Message message);

    @Insert("INSERT INTO group_chat_history(group_id, from_user_id, from_user_name, message, send_time,message_type) VALUES " +
            "(#{to},#{from},#{fromName},#{message},#{time},'text')")
    void insertGroupChatHistory(Message message);
}
