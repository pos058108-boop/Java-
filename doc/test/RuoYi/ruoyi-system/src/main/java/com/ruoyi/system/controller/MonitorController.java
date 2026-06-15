package com.ruoyi.system.controller;

import java.util.List;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.Monitor;
import com.ruoyi.system.service.IMonitorService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 显示器：尺寸、分辨率、刷新率、面板参数Controller
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Controller
@RequestMapping("/system/monitor")
public class MonitorController extends BaseController
{
    private String prefix = "system/monitor";

    @Autowired
    private IMonitorService monitorService;

    @RequiresPermissions("system:monitor:view")
    @GetMapping()
    public String monitor()
    {
        return prefix + "/monitor";
    }

    /**
     * 查询显示器：尺寸、分辨率、刷新率、面板参数列表
     */
    @RequiresPermissions("system:monitor:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Monitor monitor)
    {
        startPage();
        List<Monitor> list = monitorService.selectMonitorList(monitor);
        return getDataTable(list);
    }

    /**
     * 导出显示器：尺寸、分辨率、刷新率、面板参数列表
     */
    @RequiresPermissions("system:monitor:export")
    @Log(title = "显示器：尺寸、分辨率、刷新率、面板参数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(Monitor monitor)
    {
        List<Monitor> list = monitorService.selectMonitorList(monitor);
        ExcelUtil<Monitor> util = new ExcelUtil<Monitor>(Monitor.class);
        return util.exportExcel(list, "显示器：尺寸、分辨率、刷新率、面板参数数据");
    }

    /**
     * 新增显示器：尺寸、分辨率、刷新率、面板参数
     */
    @RequiresPermissions("system:monitor:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存显示器：尺寸、分辨率、刷新率、面板参数
     */
    @RequiresPermissions("system:monitor:add")
    @Log(title = "显示器：尺寸、分辨率、刷新率、面板参数", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(Monitor monitor)
    {
        return toAjax(monitorService.insertMonitor(monitor));
    }

    /**
     * 修改显示器：尺寸、分辨率、刷新率、面板参数
     */
    @RequiresPermissions("system:monitor:edit")
    @GetMapping("/edit/{name}")
    public String edit(@PathVariable("name") String name, ModelMap mmap)
    {
        Monitor monitor = monitorService.selectMonitorByName(name);
        mmap.put("monitor", monitor);
        return prefix + "/edit";
    }

    /**
     * 修改保存显示器：尺寸、分辨率、刷新率、面板参数
     */
    @RequiresPermissions("system:monitor:edit")
    @Log(title = "显示器：尺寸、分辨率、刷新率、面板参数", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(Monitor monitor)
    {
        return toAjax(monitorService.updateMonitor(monitor));
    }

    /**
     * 删除显示器：尺寸、分辨率、刷新率、面板参数
     */
    @RequiresPermissions("system:monitor:remove")
    @Log(title = "显示器：尺寸、分辨率、刷新率、面板参数", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(monitorService.deleteMonitorByNames(ids));
    }
}
