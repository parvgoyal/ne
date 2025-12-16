package com.example.workflow.repository;

import com.example.workflow.entity.WorkflowTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WorkflowTemplateRepository
        extends JpaRepository<WorkflowTemplate, UUID> {

    List<WorkflowTemplate> findByIsActiveTrue();
}
