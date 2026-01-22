package com.xiaolanhe.ai.domain.agent.model.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author xiaolanhe
 * @description:  执行命令实体
 * @create 2026/1/19 8:33
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExecuteCommandEntity {
    private String aiAgentId;

    private String message;

    private String sessionId;

    private Integer maxStep;
}
