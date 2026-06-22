package com.bharath.realtime_chat_application.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bharath.realtime_chat_application.dto.ChatRequest;
import com.bharath.realtime_chat_application.entity.Message;
import com.bharath.realtime_chat_application.entity.MessageStatus;
import com.bharath.realtime_chat_application.repository.MessageRepository;

@Service
public class ChatService {

    @Autowired
    private MessageRepository messageRepository;

    public Message sendMessage(ChatRequest request) {

        Message message = new Message();

        message.setSenderId(request.getSenderId());
        message.setReceiverId(request.getReceiverId());
        message.setContent(request.getContent());
        message.setCreatedAt(LocalDateTime.now());
        message.setStatus(MessageStatus.SENT);

        return messageRepository.save(message);
    }

    public List<Message> getChatHistory(Long senderId, Long receiverId) {

        return messageRepository.findBySenderIdAndReceiverId(
                senderId,
                receiverId);
    }
}