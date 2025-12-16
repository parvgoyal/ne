package com.example.workflow.entity.runtime;

import com.example.workflow.entity.WorkflowTemplate;
import com.example.workflow.enums.WorkflowInstanceStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "workflow_instance")
public class WorkflowInstance {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workflow_template_id", nullable = false)
    private WorkflowTemplate workflowTemplate;

    @Column(name = "target_module_key")
    private String targetModuleKey;

    @Column(name = "target_entity_type")
    private String targetEntityType;

    @Column(name = "target_entity_id")
    private UUID targetEntityId;

    @Column(name = "started_by")
    private UUID startedBy;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private WorkflowInstanceStatus status;

    @Column(name = "started_at")
    private Timestamp startedAt;

    @Column(name = "completed_at")
    private Timestamp completedAt;
}
