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
import com.ruoyi.system.domain.Cpu1;
import com.ruoyi.system.service.ICpu1Service;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * CPU处理器：台式机CPU核心、主频、功耗参数Controller
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Controller
@RequestMapping("/system/cpu1")
public class Cpu1Controller extends BaseController
{
    private String prefix = "system/cpu1";

    @Autowired
    private ICpu1Service cpu1Service;

    @RequiresPermissions("system:cpu1:view")
    @GetMapping()
    public String cpu1()
    {
        return prefix + "/cpu1";
    }

    /**
     * 查询CPU处理器：台式机CPU核心、主频、功耗参数列表
     */
    @RequiresPermissions("system:cpu1:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Cpu1 cpu1)
    {
        startPage();
        List<Cpu1> list = cpu1Service.selectCpu1List(cpu1);
        return getDataTable(list);
    }

    /**
     * 导出CPU处理器：台式机CPU核心、主频、功耗参数列表
     */
    @RequiresPermissions("system:cpu1:export")
    @Log(title = "CPU处理器：台式机CPU核心、主频、功耗参数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(Cpu1 cpu1)
    {
        List<Cpu1> list = cpu1Service.selectCpu1List(cpu1);
        ExcelUtil<Cpu1> util = new ExcelUtil<Cpu1>(Cpu1.class);
        return util.exportExcel(list, "CPU处理器：台式机CPU核心、主频、功耗参数数据");
    }

    /**
     * 新增CPU处理器：台式机CPU核心、主频、功耗参数
     */
    @RequiresPermissions("system:cpu1:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存CPU处理器：台式机CPU核心、主频、功耗参数
     */
    @RequiresPermissions("system:cpu1:add")
    @Log(title = "CPU处理器：台式机CPU核心、主频、功耗参数", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(Cpu1 cpu1)
    {
        return toAjax(cpu1Service.insertCpu1(cpu1));
    }

    /**
     * 修改CPU处理器：台式机CPU核心、主频、功耗参数
     */
    @RequiresPermissions("system:cpu1:edit")
    @GetMapping("/edit/{name}")
    public String edit(@PathVariable("name") String name, ModelMap mmap)
    {
        Cpu1 cpu1 = cpu1Service.selectCpu1ByName(name);
        mmap.put("cpu1", cpu1);
        return prefix + "/edit";
    }

    /**
     * 修改保存CPU处理器：台式机CPU核心、主频、功耗参数
     */
    @RequiresPermissions("system:cpu1:edit")
    @Log(title = "CPU处理器：台式机CPU核心、主频、功耗参数", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(Cpu1 cpu1)
    {
        return toAjax(cpu1Service.updateCpu1(cpu1));
    }

    /**
     * 删除CPU处理器：台式机CPU核心、主频、功耗参数
     */
    @RequiresPermissions("system:cpu1:remove")
    @Log(title = "CPU处理器：台式机CPU核心、主频、功耗参数", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(cpu1Service.deleteCpu1ByNames(ids));
    }
}
