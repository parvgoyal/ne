package com.example.workflow.enums;

public enum WorkflowStepStatus {

    PENDING,        // step created but not started
    IN_PROGRESS,    // step currently active
    APPROVED,       // step approved
    REJECTED,       // step rejected
    SKIPPED         // skipped due to parallel approval or cancellation
}
