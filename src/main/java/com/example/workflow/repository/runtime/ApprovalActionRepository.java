package com.example.workflow.repository.runtime;

import com.example.workflow.entity.runtime.ApprovalAction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ApprovalActionRepository
        extends JpaRepository<ApprovalAction, UUID> {

    long countByWorkflowStepInstanceId(UUID workflowStepInstanceId);
}
