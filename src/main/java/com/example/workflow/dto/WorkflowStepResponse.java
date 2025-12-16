package com.example.workflow.dto;

import com.example.workflow.enums.ApprovalRule;
import lombok.Data;

import java.util.UUID;

@Data
public class WorkflowStepResponse {

    private UUID id;
    private Integer stepOrder;
    private String name;
    private String description;
    private ApprovalRule approvalRule;
    private boolean optional;
}
