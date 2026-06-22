package com.bharath.realtime_chat_application.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bharath.realtime_chat_application.entity.GroupMember;

public interface GroupMemberRepository
        extends JpaRepository<GroupMember, Long> {

    List<GroupMember> findByGroupId(Long groupId);

}