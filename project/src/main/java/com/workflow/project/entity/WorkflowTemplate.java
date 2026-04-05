package com.workflow.project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "workflow_templates")
@Getter
@Setter
public class WorkflowTemplate extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Boolean isDefault = false;

    @OneToMany(mappedBy = "template", cascade = CascadeType.ALL)
    private List<GateTemplate> gates;
}
