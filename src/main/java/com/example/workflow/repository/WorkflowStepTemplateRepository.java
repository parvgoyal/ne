package com.example.workflow.repository;

import com.example.workflow.entity.WorkflowStepTemplate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WorkflowStepTemplateRepository extends JpaRepository<WorkflowStepTemplate, UUID> {}
