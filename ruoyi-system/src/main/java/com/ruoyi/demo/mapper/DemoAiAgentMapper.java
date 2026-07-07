package com.ruoyi.demo.mapper;

import java.util.List;
import com.ruoyi.demo.domain.DemoAiAgent;

/**
 * 演示-Coze云端AI智能体项目Mapper接口
 * 
 * @author ruoyi
 * @date 2026-07-01
 */
public interface DemoAiAgentMapper 
{
    /**
     * 查询演示-Coze云端AI智能体项目
     * 
     * @param agentId 演示-Coze云端AI智能体项目主键
     * @return 演示-Coze云端AI智能体项目
     */
    public DemoAiAgent selectDemoAiAgentByAgentId(Long agentId);

    /**
     * 查询演示-Coze云端AI智能体项目列表
     * 
     * @param demoAiAgent 演示-Coze云端AI智能体项目
     * @return 演示-Coze云端AI智能体项目集合
     */
    public List<DemoAiAgent> selectDemoAiAgentList(DemoAiAgent demoAiAgent);

    /**
     * 新增演示-Coze云端AI智能体项目
     * 
     * @param demoAiAgent 演示-Coze云端AI智能体项目
     * @return 结果
     */
    public int insertDemoAiAgent(DemoAiAgent demoAiAgent);

    /**
     * 修改演示-Coze云端AI智能体项目
     * 
     * @param demoAiAgent 演示-Coze云端AI智能体项目
     * @return 结果
     */
    public int updateDemoAiAgent(DemoAiAgent demoAiAgent);

    /**
     * 删除演示-Coze云端AI智能体项目
     * 
     * @param agentId 演示-Coze云端AI智能体项目主键
     * @return 结果
     */
    public int deleteDemoAiAgentByAgentId(Long agentId);

    /**
     * 批量删除演示-Coze云端AI智能体项目
     * 
     * @param agentIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDemoAiAgentByAgentIds(Long[] agentIds);
}
