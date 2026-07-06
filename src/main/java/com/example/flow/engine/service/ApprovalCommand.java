package com.example.flow.engine.service;

import java.util.Map;

public record ApprovalCommand(Long instanceId, String operatorId, String comment, Map<String, Object> context) {}
