package com.example.flow.engine.definition;

import com.example.flow.engine.domain.ApproverType;

public record ApproverDefinition(ApproverType type, String value) {
    public static ApproverDefinition user(String userId) { return new ApproverDefinition(ApproverType.USER, userId); }
    public static ApproverDefinition role(String roleCode) { return new ApproverDefinition(ApproverType.ROLE, roleCode); }
}
