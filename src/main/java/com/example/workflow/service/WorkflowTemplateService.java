package com.example.workflow.service;

import com.example.workflow.dto.*;
import com.example.workflow.entity.*;
import com.example.workflow.entity.runtime.WorkflowStepApproverTemplate;
import com.example.workflow.repository.WorkflowTemplateRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class WorkflowTemplateService {

    private final WorkflowTemplateRepository repository;

    public WorkflowTemplateService(WorkflowTemplateRepository repository) {
        this.repository = repository;
    }

    public WorkflowTemplate createFromDto(CreateWorkflowTemplateRequest request) {

        if (request.getSteps() == null || request.getSteps().isEmpty()) {
            throw new IllegalArgumentException("Workflow must have at least one step");
        }

        Timestamp now = Timestamp.from(Instant.now());

        WorkflowTemplate workflow = new WorkflowTemplate();
        workflow.setName(request.getName());
        workflow.setDescription(request.getDescription());
        workflow.setDepartmentId(request.getDepartmentId());
        workflow.setModuleKey(request.getModuleKey());
        workflow.setApprovalMode(request.getApprovalMode());
        workflow.setCreatedBy(request.getCreatedBy());
        workflow.setCreatedAt(now);
        workflow.setUpdatedAt(now);

        int order = 1;

        for (StepDto stepDto : request.getSteps()) {

            WorkflowStepTemplate step = new WorkflowStepTemplate();
            step.setWorkflowTemplate(workflow);
            step.setStepOrder(order++);
            step.setName(stepDto.getName());
            step.setDescription(stepDto.getDescription());
            step.setApprovalRule(stepDto.getApprovalRule());
            step.setRequiredCount(stepDto.getRequiredCount());
            step.setSlaHours(stepDto.getSlaHours());
            step.setOptional(stepDto.isOptional());
            step.setCreatedAt(now);
            step.setUpdatedAt(now);

            if (stepDto.getApprovers() != null) {
                for (ApproverDto a : stepDto.getApprovers()) {

                    WorkflowStepApproverTemplate approver =
                            new WorkflowStepApproverTemplate();

                    approver.setStepTemplate(step);
                    approver.setApproverType(a.getApproverType());
                    approver.setApproverRefId(a.getApproverRefId());
                    approver.setDynamicKey(a.getDynamicKey());
                    approver.setMandatory(a.isMandatory());
                    approver.setCreatedAt(now);

                    step.getApproverTemplates().add(approver);
                }
            }

            workflow.getSteps().add(step);
        }

        return repository.save(workflow);
    }

    public WorkflowTemplate getById(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Workflow not found"));
    }

    public List<WorkflowTemplate> getAllActive() {
        return repository.findByIsActiveTrue();
    }

    public WorkflowTemplate updateFromDto(UUID id, CreateWorkflowTemplateRequest request) {
        WorkflowTemplate workflow = getById(id);
        workflow.setName(request.getName());
        workflow.setDescription(request.getDescription());
        workflow.setModuleKey(request.getModuleKey());
        workflow.setApprovalMode(request.getApprovalMode());
        workflow.setUpdatedAt(Timestamp.from(Instant.now()));
        return repository.save(workflow);
    }

    public void deactivate(UUID id) {
        WorkflowTemplate workflow = getById(id);
        workflow.setActive(false);
        repository.save(workflow);
    }
}
