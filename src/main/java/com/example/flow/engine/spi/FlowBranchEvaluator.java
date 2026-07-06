package com.example.flow.engine.spi;

import java.util.Map;

public interface FlowBranchEvaluator {
    String conditionKey();
    boolean matches(Map<String, Object> context);
}
