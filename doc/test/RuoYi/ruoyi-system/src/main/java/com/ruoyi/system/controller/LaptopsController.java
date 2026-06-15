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
import com.ruoyi.system.domain.Laptops;
import com.ruoyi.system.service.ILaptopsService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 笔记本电脑Controller
 * 
 * @author ruoyi
 * @date 2026-06-05
 */
@Controller
@RequestMapping("/system/laptops")
public class LaptopsController extends BaseController
{
    private String prefix = "system/laptops";

    @Autowired
    private ILaptopsService laptopsService;

    @RequiresPermissions("system:laptops:view")
    @GetMapping()
    public String laptops()
    {
        return prefix + "/laptops";
    }

    /**
     * 查询笔记本电脑列表
     */
    @RequiresPermissions("system:laptops:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(Laptops laptops)
    {
        startPage();
        List<Laptops> list = laptopsService.selectLaptopsList(laptops);
        return getDataTable(list);
    }

    /**
     * 导出笔记本电脑列表
     */
    @RequiresPermissions("system:laptops:export")
    @Log(title = "笔记本电脑", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(Laptops laptops)
    {
        List<Laptops> list = laptopsService.selectLaptopsList(laptops);
        ExcelUtil<Laptops> util = new ExcelUtil<Laptops>(Laptops.class);
        return util.exportExcel(list, "笔记本电脑数据");
    }

    /**
     * 新增笔记本电脑
     */
    @RequiresPermissions("system:laptops:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存笔记本电脑
     */
    @RequiresPermissions("system:laptops:add")
    @Log(title = "笔记本电脑", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(Laptops laptops)
    {
        return toAjax(laptopsService.insertLaptops(laptops));
    }

    /**
     * 修改笔记本电脑
     */
    @RequiresPermissions("system:laptops:edit")
    @GetMapping("/edit/{Manufacturer}")
    public String edit(@PathVariable("Manufacturer") String Manufacturer, ModelMap mmap)
    {
        Laptops laptops = laptopsService.selectLaptopsByManufacturer(Manufacturer);
        mmap.put("laptops", laptops);
        return prefix + "/edit";
    }

    /**
     * 修改保存笔记本电脑
     */
    @RequiresPermissions("system:laptops:edit")
    @Log(title = "笔记本电脑", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(Laptops laptops)
    {
        return toAjax(laptopsService.updateLaptops(laptops));
    }

    /**
     * 删除笔记本电脑
     */
    @RequiresPermissions("system:laptops:remove")
    @Log(title = "笔记本电脑", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(laptopsService.deleteLaptopsByManufacturers(ids));
    }
}
