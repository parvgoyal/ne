package com.example.workflow.repository.runtime;

import com.example.workflow.entity.runtime.WorkflowInstance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WorkflowInstanceRepository
        extends JpaRepository<WorkflowInstance, UUID> {

    List<WorkflowInstance> findByTargetModuleKeyAndTargetEntityTypeAndTargetEntityId(
            String targetModuleKey,
            String targetEntityType,
            UUID targetEntityId
    );
}
