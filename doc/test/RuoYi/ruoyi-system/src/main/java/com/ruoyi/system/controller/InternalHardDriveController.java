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
import com.ruoyi.system.domain.InternalHardDrive;
import com.ruoyi.system.service.IInternalHardDriveService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 内置硬盘：SSD/HDD容量、类型、接口参数Controller
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Controller
@RequestMapping("/system/drive")
public class InternalHardDriveController extends BaseController
{
    private String prefix = "system/drive";

    @Autowired
    private IInternalHardDriveService internalHardDriveService;

    @RequiresPermissions("system:drive:view")
    @GetMapping()
    public String drive()
    {
        return prefix + "/drive";
    }

    /**
     * 查询内置硬盘：SSD/HDD容量、类型、接口参数列表
     */
    @RequiresPermissions("system:drive:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(InternalHardDrive internalHardDrive)
    {
        startPage();
        List<InternalHardDrive> list = internalHardDriveService.selectInternalHardDriveList(internalHardDrive);
        return getDataTable(list);
    }

    /**
     * 导出内置硬盘：SSD/HDD容量、类型、接口参数列表
     */
    @RequiresPermissions("system:drive:export")
    @Log(title = "内置硬盘：SSD/HDD容量、类型、接口参数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(InternalHardDrive internalHardDrive)
    {
        List<InternalHardDrive> list = internalHardDriveService.selectInternalHardDriveList(internalHardDrive);
        ExcelUtil<InternalHardDrive> util = new ExcelUtil<InternalHardDrive>(InternalHardDrive.class);
        return util.exportExcel(list, "内置硬盘：SSD/HDD容量、类型、接口参数数据");
    }

    /**
     * 新增内置硬盘：SSD/HDD容量、类型、接口参数
     */
    @RequiresPermissions("system:drive:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存内置硬盘：SSD/HDD容量、类型、接口参数
     */
    @RequiresPermissions("system:drive:add")
    @Log(title = "内置硬盘：SSD/HDD容量、类型、接口参数", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(InternalHardDrive internalHardDrive)
    {
        return toAjax(internalHardDriveService.insertInternalHardDrive(internalHardDrive));
    }

    /**
     * 修改内置硬盘：SSD/HDD容量、类型、接口参数
     */
    @RequiresPermissions("system:drive:edit")
    @GetMapping("/edit/{name}")
    public String edit(@PathVariable("name") String name, ModelMap mmap)
    {
        InternalHardDrive internalHardDrive = internalHardDriveService.selectInternalHardDriveByName(name);
        mmap.put("internalHardDrive", internalHardDrive);
        return prefix + "/edit";
    }

    /**
     * 修改保存内置硬盘：SSD/HDD容量、类型、接口参数
     */
    @RequiresPermissions("system:drive:edit")
    @Log(title = "内置硬盘：SSD/HDD容量、类型、接口参数", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(InternalHardDrive internalHardDrive)
    {
        return toAjax(internalHardDriveService.updateInternalHardDrive(internalHardDrive));
    }

    /**
     * 删除内置硬盘：SSD/HDD容量、类型、接口参数
     */
    @RequiresPermissions("system:drive:remove")
    @Log(title = "内置硬盘：SSD/HDD容量、类型、接口参数", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(internalHardDriveService.deleteInternalHardDriveByNames(ids));
    }
}
