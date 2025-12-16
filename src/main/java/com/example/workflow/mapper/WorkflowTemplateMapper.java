package com.example.workflow.mapper;

import com.example.workflow.dto.WorkflowStepResponse;
import com.example.workflow.dto.WorkflowTemplateResponse;
import com.example.workflow.entity.WorkflowStepTemplate;
import com.example.workflow.entity.WorkflowTemplate;

import java.util.List;
import java.util.stream.Collectors;

public class WorkflowTemplateMapper {

    public static WorkflowTemplateResponse toResponse(WorkflowTemplate template) {

        WorkflowTemplateResponse res = new WorkflowTemplateResponse();
        res.setId(template.getId());
        res.setName(template.getName());
        res.setDescription(template.getDescription());
        res.setModuleKey(template.getModuleKey());
        res.setApprovalMode(template.getApprovalMode());
        res.setActive(template.isActive());
        res.setVersion(template.getVersion());

        List<WorkflowStepResponse> steps =
                template.getSteps()
                        .stream()
                        .map(WorkflowTemplateMapper::mapStep)
                        .collect(Collectors.toList());

        res.setSteps(steps);

        return res;
    }

    private static WorkflowStepResponse mapStep(WorkflowStepTemplate step) {

        WorkflowStepResponse s = new WorkflowStepResponse();
        s.setId(step.getId());
        s.setStepOrder(step.getStepOrder());
        s.setName(step.getName());
        s.setDescription(step.getDescription());
        s.setApprovalRule(step.getApprovalRule());
        s.setOptional(step.isOptional());

        return s;
    }
}
