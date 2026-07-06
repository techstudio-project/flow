package com.example.flow.demo.domain;

import com.mybatis.flex.annotation.Id;
import com.mybatis.flex.annotation.KeyType;
import com.mybatis.flex.annotation.Table;

@Table("leave_request")
public class LeaveRequest {
    @Id(keyType = KeyType.Auto)
    private Long id;
    private String applicantId;
    private int days;
    private String reason;
    private Long flowInstanceId;

    public LeaveRequest() {}
    public LeaveRequest(String applicantId, int days, String reason) { this.applicantId = applicantId; this.days = days; this.reason = reason; }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getApplicantId() { return applicantId; } public void setApplicantId(String applicantId) { this.applicantId = applicantId; }
    public int getDays() { return days; } public void setDays(int days) { this.days = days; }
    public String getReason() { return reason; } public void setReason(String reason) { this.reason = reason; }
    public Long getFlowInstanceId() { return flowInstanceId; } public void setFlowInstanceId(Long flowInstanceId) { this.flowInstanceId = flowInstanceId; }
}
