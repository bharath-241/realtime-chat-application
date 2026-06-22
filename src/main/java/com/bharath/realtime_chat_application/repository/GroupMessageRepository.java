package com.bharath.realtime_chat_application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bharath.realtime_chat_application.entity.GroupMessage;

public interface GroupMessageRepository
        extends JpaRepository<GroupMessage, Long> {

    List<GroupMessage> findByGroupId(Long groupId);

}