package com.example.workflow.controller;

import com.example.workflow.service.WorkflowApprovalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/workflows/approvals")
public class WorkflowApprovalController {

    private final WorkflowApprovalService approvalService;

    public WorkflowApprovalController(WorkflowApprovalService approvalService) {
        this.approvalService = approvalService;
    }

    @PostMapping("/steps/{stepInstanceId}/approve")
    public ResponseEntity<String> approve(
            @PathVariable UUID stepInstanceId,
            @RequestParam UUID userId
    ) {
        approvalService.approveStep(stepInstanceId, userId);
        return ResponseEntity.ok("Step approved");
    }
}
