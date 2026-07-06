package com.example.flow.engine.service;

import com.example.flow.engine.definition.FlowDefinition;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class FlowDefinitionRegistry {
    private final ObjectMapper objectMapper;
    private final Map<String, FlowDefinition> definitions = new ConcurrentHashMap<>();

    public FlowDefinitionRegistry(ObjectMapper objectMapper) { this.objectMapper = objectMapper; }

    public FlowDefinition registerJson(String json) {
        try {
            FlowDefinition definition = objectMapper.readValue(json, FlowDefinition.class);
            definitions.put(definition.type(), definition);
            return definition;
        } catch (IOException ex) {
            throw new IllegalArgumentException("流程定义 JSON 解析失败", ex);
        }
    }

    public FlowDefinition get(String type) {
        FlowDefinition definition = definitions.get(type);
        if (definition == null) throw new IllegalArgumentException("未找到流程定义: " + type);
        return definition;
    }
}
