package com.example.workflow.controller;

import com.example.workflow.entity.runtime.WorkflowInstance;
import com.example.workflow.service.WorkflowRuntimeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/workflows/runtime")
public class WorkflowRuntimeController {

    private final WorkflowRuntimeService runtimeService;

    public WorkflowRuntimeController(WorkflowRuntimeService runtimeService) {
        this.runtimeService = runtimeService;
    }

    @PostMapping("/start")
    public ResponseEntity<WorkflowInstance> startWorkflow(
            @RequestParam UUID templateId,
            @RequestParam String targetModuleKey,
            @RequestParam String targetEntityType,
            @RequestParam UUID targetEntityId,
            @RequestParam UUID userId
    ) {
        WorkflowInstance instance =
                runtimeService.startWorkflow(
                        templateId,
                        targetModuleKey,
                        targetEntityType,
                        targetEntityId,
                        userId
                );

        return ResponseEntity.ok(instance);
    }
}
