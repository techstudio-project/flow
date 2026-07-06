package com.example.flow.engine.domain;

import com.example.flow.engine.definition.NodeDefinition;
import com.mybatis.flex.annotation.Id;
import com.mybatis.flex.annotation.KeyType;
import com.mybatis.flex.annotation.Table;

import java.time.LocalDateTime;

@Table("flow_instance")
public class FlowInstance {
    @Id(keyType = KeyType.Auto)
    private Long id;
    private String businessId;
    private String flowType;
    private String currentNodeId;
    private String currentNodeName;
    private ApprovalStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static FlowInstance start(String businessId, String flowType, NodeDefinition node) {
        FlowInstance instance = new FlowInstance();
        instance.businessId = businessId;
        instance.flowType = flowType;
        instance.moveTo(node);
        instance.status = ApprovalStatus.RUNNING;
        instance.createdAt = LocalDateTime.now();
        instance.updatedAt = instance.createdAt;
        return instance;
    }

    public void moveTo(NodeDefinition node) {
        this.currentNodeId = node.id();
        this.currentNodeName = node.name();
        this.updatedAt = LocalDateTime.now();
    }

    public void complete() {
        this.status = ApprovalStatus.APPROVED;
        this.currentNodeId = null;
        this.currentNodeName = "流程结束";
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBusinessId() { return businessId; }
    public void setBusinessId(String businessId) { this.businessId = businessId; }
    public String getFlowType() { return flowType; }
    public void setFlowType(String flowType) { this.flowType = flowType; }
    public String getCurrentNodeId() { return currentNodeId; }
    public void setCurrentNodeId(String currentNodeId) { this.currentNodeId = currentNodeId; }
    public String getCurrentNodeName() { return currentNodeName; }
    public void setCurrentNodeName(String currentNodeName) { this.currentNodeName = currentNodeName; }
    public ApprovalStatus getStatus() { return status; }
    public void setStatus(ApprovalStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
