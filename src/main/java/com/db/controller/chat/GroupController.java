package com.db.controller.chat;

import com.db.pojo.chat.Group;
import com.db.service.chat.GroupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Slf4j
@RestController
@RequestMapping("api/chat")
public class GroupController {

    @Autowired
    private GroupService groupService;
    @GetMapping("/groups")
    public ResponseEntity<List<Group>> getUserGroups(@RequestAttribute Integer userId) {
        List<Group> userGroups = groupService.getGroupsByUserId(userId);
        log.info("获取用户群组列表[{}]",userGroups);
        return ResponseEntity.ok(userGroups);
    }
}
