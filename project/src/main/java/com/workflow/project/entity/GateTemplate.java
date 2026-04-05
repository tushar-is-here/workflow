package com.workflow.project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "gates")
@Getter
@Setter
public class GateTemplate extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Integer sequenceOrder;

    @ManyToOne
    @JoinColumn(name = "template_id")
    private WorkflowTemplate template;

    @OneToMany(mappedBy = "gate", cascade = CascadeType.ALL)
    private List<ActivityTemplate> activities;
}
