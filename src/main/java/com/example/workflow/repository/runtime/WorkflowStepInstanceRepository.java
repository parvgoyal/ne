package com.example.workflow.repository.runtime;

import com.example.workflow.entity.runtime.WorkflowStepInstance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WorkflowStepInstanceRepository
        extends JpaRepository<WorkflowStepInstance, UUID> {

    List<WorkflowStepInstance> findByWorkflowInstanceId(UUID workflowInstanceId);

    List<WorkflowStepInstance> findByWorkflowInstanceIdAndStepOrder(
            UUID workflowInstanceId,
            Integer stepOrder
    );
}
