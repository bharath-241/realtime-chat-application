package com.bharath.realtime_chat_application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bharath.realtime_chat_application.entity.Group;

public interface GroupRepository
        extends JpaRepository<Group, Long> {

}