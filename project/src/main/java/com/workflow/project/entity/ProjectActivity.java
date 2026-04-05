package com.workflow.project.entity;

import com.workflow.project.enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "project_activities")
@Getter
@Setter
public class ProjectActivity extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String activityName;

    private String description;

    private LocalDate startDate;
    private LocalDate targetDate;
    private LocalDate actualCompletionDate;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "project_gate_id")
    private ProjectGate projectGate;

    @ManyToOne
    @JoinColumn(name = "responsible_user_id")
    private User responsibleUser;
}
