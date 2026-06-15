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
import com.ruoyi.system.domain.Memory;
import com.ruoyi.system.service.IMemoryService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 台式机内存：内存频率、容量、时序参数Controller
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Controller
@RequestMapping("/system/memory")
public class MemoryController extends BaseController
{
    private String prefix = "system/memory";

    @Autowired
    private IMemoryService memoryService;

    @RequiresPermissions("system:memory:view")
    @GetMapping()
    public String memory()
    {
        return prefix + "/memory";
    }

    /**
     * 查询台式机内存：内存频率、容量、时序参数列表
     */
    @RequiresPermissions("system:memory:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Memory memory)
    {
        startPage();
        List<Memory> list = memoryService.selectMemoryList(memory);
        return getDataTable(list);
    }

    /**
     * 导出台式机内存：内存频率、容量、时序参数列表
     */
    @RequiresPermissions("system:memory:export")
    @Log(title = "台式机内存：内存频率、容量、时序参数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(Memory memory)
    {
        List<Memory> list = memoryService.selectMemoryList(memory);
        ExcelUtil<Memory> util = new ExcelUtil<Memory>(Memory.class);
        return util.exportExcel(list, "台式机内存：内存频率、容量、时序参数数据");
    }

    /**
     * 新增台式机内存：内存频率、容量、时序参数
     */
    @RequiresPermissions("system:memory:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存台式机内存：内存频率、容量、时序参数
     */
    @RequiresPermissions("system:memory:add")
    @Log(title = "台式机内存：内存频率、容量、时序参数", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(Memory memory)
    {
        return toAjax(memoryService.insertMemory(memory));
    }

    /**
     * 修改台式机内存：内存频率、容量、时序参数
     */
    @RequiresPermissions("system:memory:edit")
    @GetMapping("/edit/{name}")
    public String edit(@PathVariable("name") String name, ModelMap mmap)
    {
        Memory memory = memoryService.selectMemoryByName(name);
        mmap.put("memory", memory);
        return prefix + "/edit";
    }

    /**
     * 修改保存台式机内存：内存频率、容量、时序参数
     */
    @RequiresPermissions("system:memory:edit")
    @Log(title = "台式机内存：内存频率、容量、时序参数", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(Memory memory)
    {
        return toAjax(memoryService.updateMemory(memory));
    }

    /**
     * 删除台式机内存：内存频率、容量、时序参数
     */
    @RequiresPermissions("system:memory:remove")
    @Log(title = "台式机内存：内存频率、容量、时序参数", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(memoryService.deleteMemoryByNames(ids));
    }
}
