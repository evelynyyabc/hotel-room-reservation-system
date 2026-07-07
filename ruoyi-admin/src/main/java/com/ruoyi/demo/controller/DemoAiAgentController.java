package com.ruoyi.demo.controller;

import java.util.List;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.demo.domain.DemoAiAgent;
import com.ruoyi.demo.service.IDemoAiAgentService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 演示-Coze云端AI智能体项目Controller
 * 
 * @author ruoyi
 * @date 2026-07-01
 */
@RestController
@RequestMapping("/demo/agent")
public class DemoAiAgentController extends BaseController
{
    @Autowired
    private IDemoAiAgentService demoAiAgentService;

    /**
     * 查询演示-Coze云端AI智能体项目列表
     */
    @PreAuthorize("@ss.hasPermi('demo:agent:list')")
    @GetMapping("/list")
    public TableDataInfo list(DemoAiAgent demoAiAgent)
    {
        startPage();
        List<DemoAiAgent> list = demoAiAgentService.selectDemoAiAgentList(demoAiAgent);
        return getDataTable(list);
    }

    /**
     * 导出演示-Coze云端AI智能体项目列表
     */
    @PreAuthorize("@ss.hasPermi('demo:agent:export')")
    @Log(title = "演示-Coze云端AI智能体项目", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, DemoAiAgent demoAiAgent)
    {
        List<DemoAiAgent> list = demoAiAgentService.selectDemoAiAgentList(demoAiAgent);
        ExcelUtil<DemoAiAgent> util = new ExcelUtil<DemoAiAgent>(DemoAiAgent.class);
        util.exportExcel(response, list, "演示-Coze云端AI智能体项目数据");
    }

    /**
     * 获取演示-Coze云端AI智能体项目详细信息
     */
    @PreAuthorize("@ss.hasPermi('demo:agent:query')")
    @GetMapping(value = "/{agentId}")
    public AjaxResult getInfo(@PathVariable("agentId") Long agentId)
    {
        return success(demoAiAgentService.selectDemoAiAgentByAgentId(agentId));
    }

    /**
     * 新增演示-Coze云端AI智能体项目
     */
    @PreAuthorize("@ss.hasPermi('demo:agent:add')")
    @Log(title = "演示-Coze云端AI智能体项目", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody DemoAiAgent demoAiAgent)
    {
        return toAjax(demoAiAgentService.insertDemoAiAgent(demoAiAgent));
    }

    /**
     * 修改演示-Coze云端AI智能体项目
     */
    @PreAuthorize("@ss.hasPermi('demo:agent:edit')")
    @Log(title = "演示-Coze云端AI智能体项目", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody DemoAiAgent demoAiAgent)
    {
        return toAjax(demoAiAgentService.updateDemoAiAgent(demoAiAgent));
    }

    /**
     * 删除演示-Coze云端AI智能体项目
     */
    @PreAuthorize("@ss.hasPermi('demo:agent:remove')")
    @Log(title = "演示-Coze云端AI智能体项目", businessType = BusinessType.DELETE)
	@DeleteMapping("/{agentIds}")
    public AjaxResult remove(@PathVariable Long[] agentIds)
    {
        return toAjax(demoAiAgentService.deleteDemoAiAgentByAgentIds(agentIds));
    }
}
