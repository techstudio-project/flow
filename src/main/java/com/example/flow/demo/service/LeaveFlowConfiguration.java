package com.example.flow.demo.service;

import com.example.flow.engine.service.FlowDefinitionRegistry;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LeaveFlowConfiguration {
    public static final String LEAVE_FLOW_JSON = """
            {
              "type":"LEAVE",
              "name":"请假审批流程",
              "startNodeId":"leader_approve",
              "nodes":[
                {"id":"leader_approve","name":"直属领导审批","approvers":[{"type":"ROLE","value":"LEADER"}],"branches":[{"condition":"leave.days.gt3","targetNodeId":"hr_approve"}],"defaultNext":null},
                {"id":"hr_approve","name":"HR审批","approvers":[{"type":"ROLE","value":"HR"},{"type":"USER","value":"u1001"}],"branches":[],"defaultNext":null}
              ]
            }
            """;

    @Bean
    ApplicationRunner registerLeaveFlow(FlowDefinitionRegistry registry) {
        return args -> registry.registerJson(LEAVE_FLOW_JSON);
    }
}
