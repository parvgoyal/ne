package com.example.workflow.controller;

import com.example.workflow.dto.CreateWorkflowTemplateRequest;
import com.example.workflow.dto.WorkflowTemplateResponse;
import com.example.workflow.entity.WorkflowTemplate;
import com.example.workflow.mapper.WorkflowTemplateMapper;
import com.example.workflow.service.WorkflowTemplateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/workflows/templates")
public class WorkflowTemplateController {

    private final WorkflowTemplateService service;

    public WorkflowTemplateController(WorkflowTemplateService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<WorkflowTemplateResponse> create(
            @RequestBody CreateWorkflowTemplateRequest request
    ) {
        WorkflowTemplate saved = service.createFromDto(request);
        return ResponseEntity.ok(
                WorkflowTemplateMapper.toResponse(saved)
        );
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<WorkflowTemplateResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(
                WorkflowTemplateMapper.toResponse(service.getById(id))
        );
    }

    // GET ALL ACTIVE
    @GetMapping
    public ResponseEntity<List<WorkflowTemplateResponse>> getAllActive() {
        return ResponseEntity.ok(
                service.getAllActive()
                        .stream()
                        .map(WorkflowTemplateMapper::toResponse)
                        .collect(Collectors.toList())
        );
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<WorkflowTemplateResponse> update(
            @PathVariable UUID id,
            @RequestBody CreateWorkflowTemplateRequest request
    ) {
        return ResponseEntity.ok(
                WorkflowTemplateMapper.toResponse(
                        service.updateFromDto(id, request)
                )
        );
    }

    // DELETE (SOFT)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivate(@PathVariable UUID id) {
        service.deactivate(id);
        return ResponseEntity.noContent().build();
    }
}
