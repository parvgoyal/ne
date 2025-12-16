CREATE TABLE workflow_template (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(200) NOT NULL,
    description TEXT,
    department_id UUID,
    module_key VARCHAR(100),
    approval_mode VARCHAR(20) NOT NULL, -- STEP_BY_STEP | ALL_AT_ONCE
    is_default BOOLEAN NOT NULL DEFAULT FALSE,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    version INT NOT NULL DEFAULT 1,
    created_by UUID NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW()
);
CREATE TABLE workflow_step_template (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    workflow_template_id UUID NOT NULL
        REFERENCES workflow_template(id) ON DELETE CASCADE,
    step_order INT NOT NULL,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    approval_rule VARCHAR(20) NOT NULL, -- ANY | ALL | N_OF_M
    required_count INT,
    sla_hours INT,
    is_optional BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP NOT NULL DEFAULT NOW(),
    CONSTRAINT uq_workflow_step_order
        UNIQUE (workflow_template_id, step_order)
);

CREATE TABLE workflow_step_approver_template (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    step_template_id UUID NOT NULL
        REFERENCES workflow_step_template(id) ON DELETE CASCADE,
    approver_type VARCHAR(20) NOT NULL, -- USER | ROLE | DEPARTMENT | DYNAMIC
    approver_ref_id UUID,
    dynamic_key VARCHAR(100),
    is_mandatory BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);
CREATE TABLE workflow_instance (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    workflow_template_id UUID NOT NULL
        REFERENCES workflow_template(id),
    target_module_key VARCHAR(100) NOT NULL,
    target_entity_type VARCHAR(100) NOT NULL,
    target_entity_id UUID NOT NULL,
    status VARCHAR(20) NOT NULL, -- PENDING | IN_PROGRESS | APPROVED | REJECTED | CANCELLED
    started_by UUID NOT NULL,
    started_at TIMESTAMP NOT NULL DEFAULT NOW(),
    completed_at TIMESTAMP
);

CREATE INDEX idx_workflow_instance_target
    ON workflow_instance(target_module_key, target_entity_type, target_entity_id);
CREATE TABLE workflow_step_instance (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    workflow_instance_id UUID NOT NULL
        REFERENCES workflow_instance(id) ON DELETE CASCADE,
    step_template_id UUID NOT NULL
        REFERENCES workflow_step_template(id),
    step_order INT NOT NULL,
    status VARCHAR(20) NOT NULL, -- PENDING | IN_PROGRESS | APPROVED | REJECTED | SKIPPED
    started_at TIMESTAMP,
    completed_at TIMESTAMP,
    rejected_by UUID,
    rejection_reason TEXT
);

CREATE INDEX idx_step_instance_workflow
    ON workflow_step_instance(workflow_instance_id, step_order);
CREATE TABLE approval_action (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    workflow_step_instance_id UUID NOT NULL
        REFERENCES workflow_step_instance(id) ON DELETE CASCADE,
    approver_user_id UUID NOT NULL,
    action VARCHAR(20) NOT NULL, -- APPROVED | REJECTED | REASSIGNED
    comment TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_approval_action_step
    ON approval_action(workflow_step_instance_id);
