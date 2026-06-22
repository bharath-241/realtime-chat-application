package com.bharath.realtime_chat_application.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bharath.realtime_chat_application.entity.Group;
import com.bharath.realtime_chat_application.entity.GroupMember;
import com.bharath.realtime_chat_application.repository.GroupMemberRepository;
import com.bharath.realtime_chat_application.repository.GroupRepository;

@Service
public class GroupService {

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private GroupMemberRepository groupMemberRepository;

    public Group createGroup(Group group) {
        return groupRepository.save(group);
    }

    public GroupMember addMember(Long groupId, Long userId) {

        GroupMember member = new GroupMember();

        member.setGroupId(groupId);
        member.setUserId(userId);

        return groupMemberRepository.save(member);
    }

    public List<GroupMember> getMembers(Long groupId) {
        return groupMemberRepository.findByGroupId(groupId);
    }
}