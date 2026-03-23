package com.skillsync.learningservice.service;

import com.skillsync.learningservice.dto.GroupDTO;
import com.skillsync.learningservice.entity.Group;
import com.skillsync.learningservice.entity.GroupMember;
import com.skillsync.learningservice.repository.GroupMemberRepository;
import com.skillsync.learningservice.repository.GroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;
    private final GroupMemberRepository groupMemberRepository;

    public GroupDTO createGroup(GroupDTO dto) {
        Group group = Group.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .createdBy(dto.getCreatedBy())
                .build();
        Group saved = groupRepository.save(group);
        // Auto-join creator
        groupMemberRepository.save(GroupMember.builder()
                .groupId(saved.getGroupId())
                .userId(saved.getCreatedBy())
                .build());
        return toDTO(saved);
    }

    public String joinGroup(Long groupId, Long userId) {
        groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found: " + groupId));
        if (groupMemberRepository.findByGroupIdAndUserId(groupId, userId).isPresent()) {
            return "Already a member";
        }
        groupMemberRepository.save(GroupMember.builder().groupId(groupId).userId(userId).build());
        return "Joined group successfully";
    }

    @Transactional
    public String leaveGroup(Long groupId, Long userId) {
        groupMemberRepository.deleteByGroupIdAndUserId(groupId, userId);
        return "Left group successfully";
    }

    public List<GroupDTO> getAllGroups() {
        return groupRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }

    private GroupDTO toDTO(Group group) {
        return GroupDTO.builder()
                .groupId(group.getGroupId())
                .name(group.getName())
                .description(group.getDescription())
                .createdBy(group.getCreatedBy())
                .build();
    }
}
