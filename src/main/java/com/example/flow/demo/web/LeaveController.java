package com.example.flow.demo.web;

import com.example.flow.demo.domain.LeaveRequest;
import com.example.flow.demo.service.LeaveApplicationService;
import com.example.flow.engine.domain.FlowInstance;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {
    private final LeaveApplicationService service;
    public LeaveController(LeaveApplicationService service) { this.service = service; }

    @PostMapping
    public LeaveRequest submit(@RequestBody SubmitLeaveRequest request) {
        return service.submit(request.applicantId(), request.days(), request.reason());
    }

    @PostMapping("/{flowInstanceId}/approve")
    public FlowInstance approve(@PathVariable Long flowInstanceId, @RequestBody ReviewLeaveRequest request) {
        return service.approve(flowInstanceId, request.operatorId(), request.comment(), request.days());
    }

    @PostMapping("/{flowInstanceId}/reject")
    public FlowInstance reject(@PathVariable Long flowInstanceId, @RequestBody ReviewLeaveRequest request) {
        return service.reject(flowInstanceId, request.operatorId(), request.comment(), request.days());
    }

    public record SubmitLeaveRequest(String applicantId, int days, String reason) {}
    public record ReviewLeaveRequest(String operatorId, String comment, int days) {}
}
