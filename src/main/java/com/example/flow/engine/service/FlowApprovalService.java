package com.example.flow.engine.service;

import com.example.flow.engine.definition.BranchDefinition;
import com.example.flow.engine.definition.FlowDefinition;
import com.example.flow.engine.definition.NodeDefinition;
import com.example.flow.engine.domain.*;
import com.example.flow.engine.repository.FlowHistoryMapper;
import com.example.flow.engine.repository.FlowInstanceMapper;
import com.example.flow.engine.spi.FlowBranchEvaluator;
import com.mybatis.flex.core.query.QueryWrapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class FlowApprovalService {
    private final FlowDefinitionRegistry registry;
    private final FlowInstanceMapper instanceMapper;
    private final FlowHistoryMapper historyMapper;
    private final Map<String, FlowBranchEvaluator> evaluators;

    public FlowApprovalService(FlowDefinitionRegistry registry, FlowInstanceMapper instanceMapper, FlowHistoryMapper historyMapper, List<FlowBranchEvaluator> evaluators) {
        this.registry = registry; this.instanceMapper = instanceMapper; this.historyMapper = historyMapper;
        this.evaluators = evaluators.stream().collect(Collectors.toMap(FlowBranchEvaluator::conditionKey, Function.identity()));
    }

    @Transactional
    public FlowInstance start(String flowType, String businessId) {
        FlowDefinition definition = registry.get(flowType);
        NodeDefinition startNode = definition.nodeMap().get(definition.startNodeId());
        FlowInstance instance = FlowInstance.start(businessId, flowType, startNode);
        instanceMapper.insert(instance);
        historyMapper.insert(FlowHistory.of(instance.getId(), startNode.id(), startNode.name(), null, ApprovalAction.START, "发起流程", null, startNode.id()));
        return instance;
    }

    @Transactional
    public FlowInstance approve(ApprovalCommand command) {
        FlowInstance instance = mustRunning(command.instanceId());
        FlowDefinition definition = registry.get(instance.getFlowType());
        NodeDefinition current = definition.nodeMap().get(instance.getCurrentNodeId());
        String nextNodeId = resolveNextNode(current, command.context());
        if (nextNodeId == null) {
            historyMapper.insert(FlowHistory.of(instance.getId(), current.id(), current.name(), command.operatorId(), ApprovalAction.APPROVE, command.comment(), current.id(), null));
            instance.complete();
        } else {
            NodeDefinition next = definition.nodeMap().get(nextNodeId);
            historyMapper.insert(FlowHistory.of(instance.getId(), current.id(), current.name(), command.operatorId(), ApprovalAction.APPROVE, command.comment(), current.id(), next.id()));
            instance.moveTo(next);
        }
        instanceMapper.update(instance);
        return instance;
    }

    @Transactional
    public FlowInstance reject(ApprovalCommand command) {
        FlowInstance instance = mustRunning(command.instanceId());
        List<FlowHistory> approved = historyMapper.selectListByQuery(QueryWrapper.create()
                .where("instance_id = ?", instance.getId()).and("action = ?", ApprovalAction.APPROVE.name())
                .orderBy("created_at", false));
        FlowHistory previous = approved.stream()
                .filter(h -> h.getFromNodeId() != null && !h.getFromNodeId().equals(instance.getCurrentNodeId()))
                .max(Comparator.comparing(FlowHistory::getCreatedAt))
                .orElseThrow(() -> new IllegalStateException("首节点不能驳回到上一节点"));
        FlowDefinition definition = registry.get(instance.getFlowType());
        NodeDefinition previousNode = definition.nodeMap().get(previous.getFromNodeId());
        historyMapper.insert(FlowHistory.of(instance.getId(), instance.getCurrentNodeId(), instance.getCurrentNodeName(), command.operatorId(), ApprovalAction.REJECT, command.comment(), instance.getCurrentNodeId(), previousNode.id()));
        instance.moveTo(previousNode);
        instanceMapper.update(instance);
        return instance;
    }

    private FlowInstance mustRunning(Long instanceId) {
        FlowInstance instance = instanceMapper.selectOneById(instanceId);
        if (instance == null || instance.getStatus() != ApprovalStatus.RUNNING) throw new IllegalStateException("流程不存在或非运行中");
        return instance;
    }

    private String resolveNextNode(NodeDefinition node, Map<String, Object> context) {
        if (node.branches() != null) {
            for (BranchDefinition branch : node.branches()) {
                FlowBranchEvaluator evaluator = evaluators.get(branch.condition());
                if (evaluator == null) throw new IllegalStateException("未注册分支条件: " + branch.condition());
                if (evaluator.matches(context == null ? Map.of() : context)) return branch.targetNodeId();
            }
        }
        return node.defaultNext();
    }
}
