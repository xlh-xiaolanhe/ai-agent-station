package com.xiaolanhe.ai.domain.agent.service.execute;

import com.xiaolanhe.ai.domain.agent.model.entity.ExecuteCommandEntity;

/**
 * description: 执行策略接口
 *
 * @author xiaolanhe
 * @date 2026/1/19 8:31
 */
public interface IExecuteStrategy {

    void execute(ExecuteCommandEntity requestParameter) throws Exception;
}
