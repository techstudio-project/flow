package com.example.flow.engine.definition;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public record FlowDefinition(String type, String name, String startNodeId, List<NodeDefinition> nodes) {
    public Map<String, NodeDefinition> nodeMap() {
        return nodes.stream().collect(Collectors.toMap(NodeDefinition::id, Function.identity()));
    }
}
