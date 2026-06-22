package com.bharath.realtime_chat_application.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bharath.realtime_chat_application.entity.Group;
import com.bharath.realtime_chat_application.entity.GroupMember;
import com.bharath.realtime_chat_application.service.GroupService;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    @Autowired
    private GroupService groupService;

    @PostMapping
    public Group createGroup(@RequestBody Group group) {
        return groupService.createGroup(group);
    }

    @PostMapping("/{groupId}/members")
    public GroupMember addMember(
            @PathVariable Long groupId,
            @RequestParam Long userId) {

        return groupService.addMember(groupId, userId);
    }

    @GetMapping("/{groupId}/members")
    public List<GroupMember> getMembers(
            @PathVariable Long groupId) {

        return groupService.getMembers(groupId);
    }
}