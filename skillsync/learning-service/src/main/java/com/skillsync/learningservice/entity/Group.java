package com.skillsync.learningservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "learning_groups")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long groupId;

    private String name;

    private String description;

    private Long createdBy;
}
