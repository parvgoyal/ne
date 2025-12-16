package com.example.workflow.entity.runtime;

import com.example.workflow.entity.WorkflowStepTemplate;
import com.example.workflow.enums.ApproverType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "workflow_step_approver_template")
public class WorkflowStepApproverTemplate {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "step_template_id", nullable = false)
    private WorkflowStepTemplate stepTemplate;

    @Enumerated(EnumType.STRING)
    @Column(name = "approver_type", nullable = false)
    private ApproverType approverType;

    @Column(name = "approver_ref_id")
    private UUID approverRefId;

    @Column(name = "dynamic_key")
    private String dynamicKey;

    @Column(name = "is_mandatory", nullable = false)
    private boolean mandatory = true;

    @Column(name = "created_at", nullable = false)
    private Timestamp createdAt;
}
