package com.example.flow.demo.service;

import com.example.flow.engine.spi.FlowBranchEvaluator;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class LongLeaveBranchEvaluator implements FlowBranchEvaluator {
    @Override public String conditionKey() { return "leave.days.gt3"; }
    @Override public boolean matches(Map<String, Object> context) {
        Object days = context.get("days");
        if (days instanceof Number number) return number.intValue() > 3;
        return days != null && Integer.parseInt(days.toString()) > 3;
    }
}
