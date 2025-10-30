package com.db.controller.chat;

import com.db.pojo.PageResult;
import com.db.pojo.Result;
import com.db.pojo.chat.GroupChatHistory;
import com.db.pojo.chat.UserChatHistory;
import com.db.service.chat.ChatHistoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("api/chat/chatHistory")
public class ChatHistoryController {

    @Autowired
    private ChatHistoryService chatHistoryService;

    @GetMapping("/userChatHistory/{fromUserId}/{toUserId}")
    public Result<PageResult<UserChatHistory>> getUserChatHistory(
            @PathVariable Integer fromUserId,
            @PathVariable Integer toUserId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "20") Integer pageSize
            )
    {
        log.info("私聊：[{}],[{}]",fromUserId,toUserId);
        try {
            return Result.handlePagination(pageNum,pageSize,
                    ()->chatHistoryService.getUserChatHistory(fromUserId,toUserId));
        } catch (Exception e) {
            return Result.error("ERROR:" + e.getMessage());
        }
    }
    @GetMapping("/groupChatHistory/{groupId}")
    public Result<PageResult<GroupChatHistory>> getGroupChatHistory(
            @PathVariable Integer groupId,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "20") Integer pageSize
            )
    {
        log.info("群聊：[{}]",groupId);
        try {
            return Result.handlePagination(pageNum,pageSize,
                    ()->chatHistoryService.getGroupChatHistory(groupId));
        } catch (Exception e) {
            return Result.error("ERROR:" + e.getMessage());
        }
    }

}
