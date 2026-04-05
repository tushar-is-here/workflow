package com.workflow.project.entity;

import com.workflow.project.enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "project_gates")
@Getter
@Setter
public class ProjectGate extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String gateName;

    private Integer sequenceOrder;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;

    @OneToMany(mappedBy = "projectGate", cascade = CascadeType.ALL)
    private List<ProjectActivity> activities;
}
