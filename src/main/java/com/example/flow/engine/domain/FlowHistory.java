package com.example.flow.engine.domain;

import com.mybatis.flex.annotation.Id;
import com.mybatis.flex.annotation.KeyType;
import com.mybatis.flex.annotation.Table;

import java.time.LocalDateTime;

@Table("flow_history")
public class FlowHistory {
    @Id(keyType = KeyType.Auto)
    private Long id;
    private Long instanceId;
    private String nodeId;
    private String nodeName;
    private String operatorId;
    private ApprovalAction action;
    private String comment;
    private String fromNodeId;
    private String toNodeId;
    private LocalDateTime createdAt;

    public static FlowHistory of(Long instanceId, String nodeId, String nodeName, String operatorId, ApprovalAction action, String comment, String fromNodeId, String toNodeId) {
        FlowHistory history = new FlowHistory();
        history.instanceId = instanceId; history.nodeId = nodeId; history.nodeName = nodeName; history.operatorId = operatorId;
        history.action = action; history.comment = comment; history.fromNodeId = fromNodeId; history.toNodeId = toNodeId; history.createdAt = LocalDateTime.now();
        return history;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public Long getInstanceId() { return instanceId; } public void setInstanceId(Long instanceId) { this.instanceId = instanceId; }
    public String getNodeId() { return nodeId; } public void setNodeId(String nodeId) { this.nodeId = nodeId; }
    public String getNodeName() { return nodeName; } public void setNodeName(String nodeName) { this.nodeName = nodeName; }
    public String getOperatorId() { return operatorId; } public void setOperatorId(String operatorId) { this.operatorId = operatorId; }
    public ApprovalAction getAction() { return action; } public void setAction(ApprovalAction action) { this.action = action; }
    public String getComment() { return comment; } public void setComment(String comment) { this.comment = comment; }
    public String getFromNodeId() { return fromNodeId; } public void setFromNodeId(String fromNodeId) { this.fromNodeId = fromNodeId; }
    public String getToNodeId() { return toNodeId; } public void setToNodeId(String toNodeId) { this.toNodeId = toNodeId; }
    public LocalDateTime getCreatedAt() { return createdAt; } public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
