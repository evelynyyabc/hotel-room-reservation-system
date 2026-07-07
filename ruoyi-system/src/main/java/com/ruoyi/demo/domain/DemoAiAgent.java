package com.ruoyi.demo.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 演示-Coze云端AI智能体项目对象 demo_ai_agent
 * 
 * @author ruoyi
 * @date 2026-07-01
 */
public class DemoAiAgent extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 智能体主键ID */
    private Long agentId;

    /** 智能体名称 */
    @Excel(name = "智能体名称")
    private String agentName;

    /** 绑定大模型 */
    @Excel(name = "绑定大模型")
    private String agentModel;

    /** 智能体类型 0问答助手 1数据分析 2代码生成 */
    @Excel(name = "智能体类型 0问答助手 1数据分析 2代码生成")
    private String agentType;

    /** 模型调用密钥 */
    private String apiKey;

    /** 启用状态 0正常 1停用 */
    @Excel(name = "启用状态 0正常 1停用")
    private String agentStatus;

    /** 删除标志 0存在 2删除 */
    private String delFlag;

    public void setAgentId(Long agentId) 
    {
        this.agentId = agentId;
    }

    public Long getAgentId() 
    {
        return agentId;
    }

    public void setAgentName(String agentName) 
    {
        this.agentName = agentName;
    }

    public String getAgentName() 
    {
        return agentName;
    }

    public void setAgentModel(String agentModel) 
    {
        this.agentModel = agentModel;
    }

    public String getAgentModel() 
    {
        return agentModel;
    }

    public void setAgentType(String agentType) 
    {
        this.agentType = agentType;
    }

    public String getAgentType() 
    {
        return agentType;
    }

    public void setApiKey(String apiKey) 
    {
        this.apiKey = apiKey;
    }

    public String getApiKey() 
    {
        return apiKey;
    }

    public void setAgentStatus(String agentStatus) 
    {
        this.agentStatus = agentStatus;
    }

    public String getAgentStatus() 
    {
        return agentStatus;
    }

    public void setDelFlag(String delFlag) 
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag() 
    {
        return delFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("agentId", getAgentId())
            .append("agentName", getAgentName())
            .append("agentModel", getAgentModel())
            .append("agentType", getAgentType())
            .append("apiKey", getApiKey())
            .append("agentStatus", getAgentStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("delFlag", getDelFlag())
            .toString();
    }
}
