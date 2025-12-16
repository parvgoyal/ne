package com.example.workflow.service;

import com.example.workflow.entity.WorkflowTemplate;
import com.example.workflow.entity.runtime.ApprovalAction;
import com.example.workflow.entity.runtime.WorkflowInstance;
import com.example.workflow.entity.runtime.WorkflowStepInstance;
import com.example.workflow.enums.ApprovalMode;
import com.example.workflow.enums.WorkflowInstanceStatus;
import com.example.workflow.enums.WorkflowStepStatus;
import com.example.workflow.repository.runtime.ApprovalActionRepository;
import com.example.workflow.repository.runtime.WorkflowInstanceRepository;
import com.example.workflow.repository.runtime.WorkflowStepInstanceRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class WorkflowApprovalService {

    private final WorkflowInstanceRepository workflowInstanceRepo;
    private final WorkflowStepInstanceRepository stepInstanceRepo;
    private final ApprovalActionRepository approvalActionRepo;

    public WorkflowApprovalService(
            WorkflowInstanceRepository workflowInstanceRepo,
            WorkflowStepInstanceRepository stepInstanceRepo,
            ApprovalActionRepository approvalActionRepo
    ) {
        this.workflowInstanceRepo = workflowInstanceRepo;
        this.stepInstanceRepo = stepInstanceRepo;
        this.approvalActionRepo = approvalActionRepo;
    }

    @Transactional
    public void approveStep(UUID stepInstanceId, UUID approverUserId) {

        WorkflowStepInstance step = stepInstanceRepo.findById(stepInstanceId)
                .orElseThrow(() -> new RuntimeException("Step not found"));

        WorkflowInstance workflow = step.getWorkflowInstance();
        WorkflowTemplate template = workflow.getWorkflowTemplate();

        // save approval action
        ApprovalAction action = new ApprovalAction();
        action.setWorkflowStepInstance(step);
        action.setApproverUserId(approverUserId);
        action.setAction("APPROVED");
        action.setCreatedAt(Timestamp.from(Instant.now()));
        approvalActionRepo.save(action);

        // ANY rule
        if (step.getStepTemplate().getApprovalRule().name().equals("ANY")) {
            completeStep(step);
            activateNextStep(workflow, step.getStepOrder());
            return;
        }

        // ALL rule
        if (step.getStepTemplate().getApprovalRule().name().equals("ALL")) {
            long approvals =
                    approvalActionRepo.countByWorkflowStepInstanceId(step.getId());

            int required =
                    step.getStepTemplate().getApproverTemplates().size();

            if (approvals >= required) {
                completeStep(step);
                activateNextStep(workflow, step.getStepOrder());
            }
            return;
        }

        // PARALLEL MODE
        if (template.getApprovalMode() == ApprovalMode.ALL_AT_ONCE) {
            workflow.setStatus(WorkflowInstanceStatus.APPROVED);
            workflow.setCompletedAt(Timestamp.from(Instant.now()));
            workflowInstanceRepo.save(workflow);
            skipRemainingSteps(workflow);
        }
    }

    // ---------------- HELPERS ----------------

    private void completeStep(WorkflowStepInstance step) {
        step.setStatus(WorkflowStepStatus.APPROVED);
        step.setCompletedAt(Timestamp.from(Instant.now()));
        stepInstanceRepo.save(step);
    }

    private void activateNextStep(WorkflowInstance workflow, int currentOrder) {
        List<WorkflowStepInstance> nextSteps =
                stepInstanceRepo.findByWorkflowInstanceIdAndStepOrder(
                        workflow.getId(),
                        currentOrder + 1
                );

        for (WorkflowStepInstance next : nextSteps) {
            next.setStatus(WorkflowStepStatus.PENDING);
            next.setStartedAt(Timestamp.from(Instant.now()));
            stepInstanceRepo.save(next);
        }
    }

    private void skipRemainingSteps(WorkflowInstance workflow) {
        List<WorkflowStepInstance> steps =
                stepInstanceRepo.findByWorkflowInstanceId(workflow.getId());

        for (WorkflowStepInstance step : steps) {
            if (step.getStatus() != WorkflowStepStatus.APPROVED) {
                step.setStatus(WorkflowStepStatus.SKIPPED);
                stepInstanceRepo.save(step);
            }
        }
    }
}
