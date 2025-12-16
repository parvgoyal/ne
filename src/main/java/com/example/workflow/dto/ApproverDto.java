package com.example.workflow.dto;

import com.example.workflow.enums.ApproverType;
import lombok.Data;

import java.util.UUID;

@Data
public class ApproverDto {
    private ApproverType approverType;
    private UUID approverRefId;
    private String dynamicKey;
    private boolean mandatory = true;
}
