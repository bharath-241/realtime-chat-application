package com.bharath.realtime_chat_application.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bharath.realtime_chat_application.dto.ChatRequest;
import com.bharath.realtime_chat_application.entity.Message;
import com.bharath.realtime_chat_application.service.ChatService;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping("/send")
    public Message sendMessage(@RequestBody ChatRequest request) {
        return chatService.sendMessage(request);
    }

    @GetMapping("/history")
    public List<Message> getHistory(
            @RequestParam Long senderId,
            @RequestParam Long receiverId) {

        return chatService.getChatHistory(
                senderId,
                receiverId);
    }
}