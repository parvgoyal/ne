package com.example.workflow.service;

import com.example.workflow.entity.WorkflowStepTemplate;
import com.example.workflow.entity.runtime.WorkflowInstance;
import com.example.workflow.entity.runtime.WorkflowStepInstance;
import com.example.workflow.enums.WorkflowInstanceStatus;
import com.example.workflow.enums.WorkflowStepStatus;
import com.example.workflow.repository.WorkflowTemplateRepository;
import com.example.workflow.repository.runtime.WorkflowInstanceRepository;
import com.example.workflow.repository.runtime.WorkflowStepInstanceRepository;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;

@Service
public class WorkflowRuntimeService {

    private final WorkflowTemplateRepository templateRepo;
    private final WorkflowInstanceRepository instanceRepo;
    private final WorkflowStepInstanceRepository stepInstanceRepo;

    public WorkflowRuntimeService(
            WorkflowTemplateRepository templateRepo,
            WorkflowInstanceRepository instanceRepo,
            WorkflowStepInstanceRepository stepInstanceRepo
    ) {
        this.templateRepo = templateRepo;
        this.instanceRepo = instanceRepo;
        this.stepInstanceRepo = stepInstanceRepo;
    }

    public WorkflowInstance startWorkflow(
            UUID templateId,
            String moduleKey,
            String entityType,
            UUID entityId,
            UUID userId
    ) {

        var template = templateRepo.findById(templateId)
                .orElseThrow(() -> new RuntimeException("Template not found"));

        WorkflowInstance instance = new WorkflowInstance();
        instance.setWorkflowTemplate(template);
        instance.setTargetModuleKey(moduleKey);
        instance.setTargetEntityType(entityType);
        instance.setTargetEntityId(entityId);
        instance.setStartedBy(userId);
        instance.setStatus(WorkflowInstanceStatus.IN_PROGRESS);
        instance.setStartedAt(Timestamp.from(Instant.now()));

        instanceRepo.save(instance);

        for (WorkflowStepTemplate step : template.getSteps()) {
            WorkflowStepInstance si = new WorkflowStepInstance();
            si.setWorkflowInstance(instance);
            si.setStepTemplate(step);
            si.setStepOrder(step.getStepOrder());

            if (step.getStepOrder() == 1) {
                si.setStatus(WorkflowStepStatus.IN_PROGRESS);
                si.setStartedAt(Timestamp.from(Instant.now()));
            } else {
                si.setStatus(WorkflowStepStatus.PENDING);
            }

            stepInstanceRepo.save(si);
        }

        return instance;
    }
}
