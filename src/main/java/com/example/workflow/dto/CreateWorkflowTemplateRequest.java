package com.example.workflow.dto;

import com.example.workflow.enums.ApprovalMode;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class CreateWorkflowTemplateRequest {
    private String name;
    private String description;
    private UUID departmentId;
    private String moduleKey;
    private ApprovalMode approvalMode;
    private UUID createdBy;
    private List<StepDto> steps;
}

