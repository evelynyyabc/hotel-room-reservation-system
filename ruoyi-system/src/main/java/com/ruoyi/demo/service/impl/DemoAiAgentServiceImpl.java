package com.ruoyi.demo.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.demo.mapper.DemoAiAgentMapper;
import com.ruoyi.demo.domain.DemoAiAgent;
import com.ruoyi.demo.service.IDemoAiAgentService;

/**
 * 演示-Coze云端AI智能体项目Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-07-01
 */
@Service
public class DemoAiAgentServiceImpl implements IDemoAiAgentService 
{
    @Autowired
    private DemoAiAgentMapper demoAiAgentMapper;

    /**
     * 查询演示-Coze云端AI智能体项目
     * 
     * @param agentId 演示-Coze云端AI智能体项目主键
     * @return 演示-Coze云端AI智能体项目
     */
    @Override
    public DemoAiAgent selectDemoAiAgentByAgentId(Long agentId)
    {
        return demoAiAgentMapper.selectDemoAiAgentByAgentId(agentId);
    }

    /**
     * 查询演示-Coze云端AI智能体项目列表
     * 
     * @param demoAiAgent 演示-Coze云端AI智能体项目
     * @return 演示-Coze云端AI智能体项目
     */
    @Override
    public List<DemoAiAgent> selectDemoAiAgentList(DemoAiAgent demoAiAgent)
    {
        return demoAiAgentMapper.selectDemoAiAgentList(demoAiAgent);
    }

    /**
     * 新增演示-Coze云端AI智能体项目
     * 
     * @param demoAiAgent 演示-Coze云端AI智能体项目
     * @return 结果
     */
    @Override
    public int insertDemoAiAgent(DemoAiAgent demoAiAgent)
    {
        demoAiAgent.setCreateTime(DateUtils.getNowDate());
        return demoAiAgentMapper.insertDemoAiAgent(demoAiAgent);
    }

    /**
     * 修改演示-Coze云端AI智能体项目
     * 
     * @param demoAiAgent 演示-Coze云端AI智能体项目
     * @return 结果
     */
    @Override
    public int updateDemoAiAgent(DemoAiAgent demoAiAgent)
    {
        demoAiAgent.setUpdateTime(DateUtils.getNowDate());
        return demoAiAgentMapper.updateDemoAiAgent(demoAiAgent);
    }

    /**
     * 批量删除演示-Coze云端AI智能体项目
     * 
     * @param agentIds 需要删除的演示-Coze云端AI智能体项目主键
     * @return 结果
     */
    @Override
    public int deleteDemoAiAgentByAgentIds(Long[] agentIds)
    {
        return demoAiAgentMapper.deleteDemoAiAgentByAgentIds(agentIds);
    }

    /**
     * 删除演示-Coze云端AI智能体项目信息
     * 
     * @param agentId 演示-Coze云端AI智能体项目主键
     * @return 结果
     */
    @Override
    public int deleteDemoAiAgentByAgentId(Long agentId)
    {
        return demoAiAgentMapper.deleteDemoAiAgentByAgentId(agentId);
    }
}
