package com.example.workflow.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class WorkflowActionRequest {
    private String method; // CREATE, GET, UPDATE, DELETE
    private UUID workflowId; // used for GET, UPDATE, DELETE
    private CreateWorkflowTemplateRequest data; // used for CREATE & UPDATE
}
