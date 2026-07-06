package com.example.flow;

import com.example.flow.demo.domain.LeaveRequest;
import com.example.flow.demo.service.LeaveApplicationService;
import com.example.flow.engine.domain.ApprovalStatus;
import com.example.flow.engine.domain.FlowInstance;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class FlowApprovalServiceTest {
    @Autowired LeaveApplicationService leaveService;

    @Test
    void shortLeaveFinishesAfterLeaderApproval() {
        LeaveRequest leave = leaveService.submit("u1", 2, "短假");
        FlowInstance instance = leaveService.approve(leave.getFlowInstanceId(), "leader", "同意", leave.getDays());
        assertThat(instance.getStatus()).isEqualTo(ApprovalStatus.APPROVED);
        assertThat(instance.getCurrentNodeId()).isNull();
    }

    @Test
    void longLeaveBranchesToHrAndCanRejectBackToLeader() {
        LeaveRequest leave = leaveService.submit("u2", 5, "长假");
        FlowInstance hr = leaveService.approve(leave.getFlowInstanceId(), "leader", "同意", leave.getDays());
        assertThat(hr.getStatus()).isEqualTo(ApprovalStatus.RUNNING);
        assertThat(hr.getCurrentNodeId()).isEqualTo("hr_approve");

        FlowInstance leaderAgain = leaveService.reject(hr.getId(), "hr", "补充材料", leave.getDays());
        assertThat(leaderAgain.getCurrentNodeId()).isEqualTo("leader_approve");
    }
}
