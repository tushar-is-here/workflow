package com.workflow.project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "activities")
@Getter
@Setter
public class ActivityTemplate extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private Integer sequenceOrder;

    @ManyToOne
    @JoinColumn(name = "gate_id")
    private GateTemplate gate;
}