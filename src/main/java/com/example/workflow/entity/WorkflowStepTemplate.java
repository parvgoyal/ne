package com.example.workflow.entity;

import com.example.workflow.entity.runtime.WorkflowStepApproverTemplate;
import com.example.workflow.enums.ApprovalRule;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "workflow_step_template")
public class WorkflowStepTemplate {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workflow_template_id", nullable = false)
    private WorkflowTemplate workflowTemplate;

    @Column(name = "step_order", nullable = false)
    private Integer stepOrder;

    @Column(nullable = false)
    private String name;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "approval_rule", nullable = false)
    private ApprovalRule approvalRule;

    private Integer requiredCount;
    private Integer slaHours;

    @Column(name = "is_optional", nullable = false)
    private boolean optional = false;

    @OneToMany(
            mappedBy = "stepTemplate",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<WorkflowStepApproverTemplate> approverTemplates = new ArrayList<>();

    @Column(name = "created_at")
    private Timestamp createdAt;

    @Column(name = "updated_at")
    private Timestamp updatedAt;
}
