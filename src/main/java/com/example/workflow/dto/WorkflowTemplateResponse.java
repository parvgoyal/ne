package com.example.workflow.dto;

import com.example.workflow.enums.ApprovalMode;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class WorkflowTemplateResponse {

    private UUID id;
    private String name;
    private String description;
    private String moduleKey;
    private ApprovalMode approvalMode;
    private boolean active;
    private int version;

    private List<WorkflowStepResponse> steps;
}
