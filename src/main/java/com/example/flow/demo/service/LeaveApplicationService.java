package com.example.flow.demo.service;

import com.example.flow.demo.domain.LeaveRequest;
import com.example.flow.demo.domain.LeaveRequestMapper;
import com.example.flow.engine.domain.FlowInstance;
import com.example.flow.engine.service.ApprovalCommand;
import com.example.flow.engine.service.FlowApprovalService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class LeaveApplicationService {
    private final LeaveRequestMapper leaveMapper;
    private final FlowApprovalService flowApprovalService;

    public LeaveApplicationService(LeaveRequestMapper leaveMapper, FlowApprovalService flowApprovalService) {
        this.leaveMapper = leaveMapper; this.flowApprovalService = flowApprovalService;
    }

    @Transactional
    public LeaveRequest submit(String applicantId, int days, String reason) {
        LeaveRequest leave = new LeaveRequest(applicantId, days, reason);
        leaveMapper.insert(leave);
        FlowInstance instance = flowApprovalService.start("LEAVE", leave.getId().toString());
        leave.setFlowInstanceId(instance.getId());
        leaveMapper.update(leave);
        return leave;
    }

    public FlowInstance approve(Long flowInstanceId, String operatorId, String comment, int days) {
        return flowApprovalService.approve(new ApprovalCommand(flowInstanceId, operatorId, comment, Map.of("days", days)));
    }

    public FlowInstance reject(Long flowInstanceId, String operatorId, String comment, int days) {
        return flowApprovalService.reject(new ApprovalCommand(flowInstanceId, operatorId, comment, Map.of("days", days)));
    }
}
