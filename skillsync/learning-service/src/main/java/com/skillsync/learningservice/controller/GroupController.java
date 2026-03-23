package com.skillsync.learningservice.controller;

import com.skillsync.learningservice.dto.GroupDTO;
import com.skillsync.learningservice.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/groups")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    @PostMapping
    public ResponseEntity<GroupDTO> createGroup(@RequestBody GroupDTO dto) {
        return ResponseEntity.ok(groupService.createGroup(dto));
    }

    @PostMapping("/{id}/join")
    public ResponseEntity<String> joinGroup(@PathVariable Long id, @RequestParam Long userId) {
        return ResponseEntity.ok(groupService.joinGroup(id, userId));
    }

    @PostMapping("/{id}/leave")
    public ResponseEntity<String> leaveGroup(@PathVariable Long id, @RequestParam Long userId) {
        return ResponseEntity.ok(groupService.leaveGroup(id, userId));
    }

    @GetMapping
    public ResponseEntity<List<GroupDTO>> getAllGroups() {
        return ResponseEntity.ok(groupService.getAllGroups());
    }
}
