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
import com.ruoyi.system.domain.Motherboard;
import com.ruoyi.system.service.IMotherboardService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 主板：CPU插槽、版型、支持内存、颜色参数Controller
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Controller
@RequestMapping("/system/motherboard")
public class MotherboardController extends BaseController
{
    private String prefix = "system/motherboard";

    @Autowired
    private IMotherboardService motherboardService;

    @RequiresPermissions("system:motherboard:view")
    @GetMapping()
    public String motherboard()
    {
        return prefix + "/motherboard";
    }

    /**
     * 查询主板：CPU插槽、版型、支持内存、颜色参数列表
     */
    @RequiresPermissions("system:motherboard:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Motherboard motherboard)
    {
        startPage();
        List<Motherboard> list = motherboardService.selectMotherboardList(motherboard);
        return getDataTable(list);
    }

    /**
     * 导出主板：CPU插槽、版型、支持内存、颜色参数列表
     */
    @RequiresPermissions("system:motherboard:export")
    @Log(title = "主板：CPU插槽、版型、支持内存、颜色参数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(Motherboard motherboard)
    {
        List<Motherboard> list = motherboardService.selectMotherboardList(motherboard);
        ExcelUtil<Motherboard> util = new ExcelUtil<Motherboard>(Motherboard.class);
        return util.exportExcel(list, "主板：CPU插槽、版型、支持内存、颜色参数数据");
    }

    /**
     * 新增主板：CPU插槽、版型、支持内存、颜色参数
     */
    @RequiresPermissions("system:motherboard:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存主板：CPU插槽、版型、支持内存、颜色参数
     */
    @RequiresPermissions("system:motherboard:add")
    @Log(title = "主板：CPU插槽、版型、支持内存、颜色参数", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(Motherboard motherboard)
    {
        return toAjax(motherboardService.insertMotherboard(motherboard));
    }

    /**
     * 修改主板：CPU插槽、版型、支持内存、颜色参数
     */
    @RequiresPermissions("system:motherboard:edit")
    @GetMapping("/edit/{name}")
    public String edit(@PathVariable("name") String name, ModelMap mmap)
    {
        Motherboard motherboard = motherboardService.selectMotherboardByName(name);
        mmap.put("motherboard", motherboard);
        return prefix + "/edit";
    }

    /**
     * 修改保存主板：CPU插槽、版型、支持内存、颜色参数
     */
    @RequiresPermissions("system:motherboard:edit")
    @Log(title = "主板：CPU插槽、版型、支持内存、颜色参数", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(Motherboard motherboard)
    {
        return toAjax(motherboardService.updateMotherboard(motherboard));
    }

    /**
     * 删除主板：CPU插槽、版型、支持内存、颜色参数
     */
    @RequiresPermissions("system:motherboard:remove")
    @Log(title = "主板：CPU插槽、版型、支持内存、颜色参数", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(motherboardService.deleteMotherboardByNames(ids));
    }
}
