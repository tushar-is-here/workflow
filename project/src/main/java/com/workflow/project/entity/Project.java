package com.workflow.project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "projects")
@Getter
@Setter
public class Project extends BaseEntity {

    @Id
    private String id;

    private String projectName;
    private String projectCode;
    private String partName;

    private String customerName;
    private String productionPlant;

    private LocalDate sopTargetDate;

    @ManyToOne
    @JoinColumn(name = "project_manager_id")
    private User projectManager;

    private String status;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL)
    private List<ProjectGate> gates;
}
