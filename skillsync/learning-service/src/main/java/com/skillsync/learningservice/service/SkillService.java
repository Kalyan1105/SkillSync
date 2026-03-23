package com.skillsync.learningservice.service;

import com.skillsync.learningservice.dto.SkillDTO;
import com.skillsync.learningservice.entity.Skill;
import com.skillsync.learningservice.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SkillService {

    private final SkillRepository skillRepository;

    public SkillDTO createSkill(SkillDTO dto) {
        Skill skill = Skill.builder().name(dto.getName()).build();
        Skill saved = skillRepository.save(skill);
        return SkillDTO.builder().skillId(saved.getSkillId()).name(saved.getName()).build();
    }

    public List<SkillDTO> getAllSkills() {
        return skillRepository.findAll().stream()
                .map(s -> SkillDTO.builder().skillId(s.getSkillId()).name(s.getName()).build())
                .collect(Collectors.toList());
    }
}
