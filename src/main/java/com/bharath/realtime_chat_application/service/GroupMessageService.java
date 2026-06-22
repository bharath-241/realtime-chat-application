package com.bharath.realtime_chat_application.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bharath.realtime_chat_application.entity.GroupMessage;
import com.bharath.realtime_chat_application.repository.GroupMessageRepository;

@Service
public class GroupMessageService {

    @Autowired
    private GroupMessageRepository groupMessageRepository;

    public GroupMessage sendGroupMessage(
            Long groupId,
            Long senderId,
            String content) {

        GroupMessage message = new GroupMessage();

        message.setGroupId(groupId);
        message.setSenderId(senderId);
        message.setContent(content);
        message.setCreatedAt(LocalDateTime.now());

        return groupMessageRepository.save(message);
    }

    public List<GroupMessage> getGroupMessages(Long groupId) {

        return groupMessageRepository.findByGroupId(groupId);

    }
}