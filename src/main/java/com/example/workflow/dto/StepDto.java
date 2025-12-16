package com.example.workflow.dto;

import com.example.workflow.enums.ApprovalRule;
import lombok.Data;

import java.util.List;

@Data
public class StepDto {
    private String name;
    private String description;
    private ApprovalRule approvalRule;
    private Integer requiredCount;
    private Integer slaHours;
    private boolean optional;
    private List<ApproverDto> approvers;
}
