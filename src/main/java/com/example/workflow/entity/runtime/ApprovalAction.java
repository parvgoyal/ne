package com.example.workflow.entity.runtime;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "approval_action")
@Data
public class ApprovalAction {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workflow_step_instance_id", nullable = false)
    private WorkflowStepInstance workflowStepInstance;

    @Column(name = "approver_user_id")
    private UUID approverUserId;

    private String action; // APPROVED, REJECTED

    private String comment;

    private Timestamp createdAt;

    @PrePersist
    void onCreate() {
        createdAt = new Timestamp(System.currentTimeMillis());
    }
}
