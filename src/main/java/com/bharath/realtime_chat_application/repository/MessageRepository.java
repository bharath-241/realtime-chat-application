package com.bharath.realtime_chat_application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bharath.realtime_chat_application.entity.Message;

public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findBySenderIdAndReceiverId(
            Long senderId,
            Long receiverId);

}