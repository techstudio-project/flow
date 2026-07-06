package com.example.flow.engine.definition;

import java.util.List;

public record NodeDefinition(String id, String name, List<ApproverDefinition> approvers, List<BranchDefinition> branches, String defaultNext) {
    public boolean isEnd() { return defaultNext == null && (branches == null || branches.isEmpty()); }
}
