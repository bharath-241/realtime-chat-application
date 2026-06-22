package com.bharath.realtime_chat_application.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bharath.realtime_chat_application.entity.GroupMessage;
import com.bharath.realtime_chat_application.service.GroupMessageService;

@RestController
@RequestMapping("/api/group-messages")
public class GroupMessageController {

    @Autowired
    private GroupMessageService groupMessageService;

    @PostMapping
    public GroupMessage sendMessage(
            @RequestParam Long groupId,
            @RequestParam Long senderId,
            @RequestParam String content) {

        return groupMessageService.sendGroupMessage(
                groupId,
                senderId,
                content);

    }

    @GetMapping("/{groupId}")
    public List<GroupMessage> getMessages(
            @PathVariable Long groupId) {

        return groupMessageService.getGroupMessages(groupId);

    }
}