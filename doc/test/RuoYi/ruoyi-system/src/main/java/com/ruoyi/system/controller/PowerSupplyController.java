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
import com.ruoyi.system.domain.PowerSupply;
import com.ruoyi.system.service.IPowerSupplyService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 电源：功率、能效等级、模组类型参数Controller
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Controller
@RequestMapping("/system/supply")
public class PowerSupplyController extends BaseController
{
    private String prefix = "system/supply";

    @Autowired
    private IPowerSupplyService powerSupplyService;

    @RequiresPermissions("system:supply:view")
    @GetMapping()
    public String supply()
    {
        return prefix + "/supply";
    }

    /**
     * 查询电源：功率、能效等级、模组类型参数列表
     */
    @RequiresPermissions("system:supply:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(PowerSupply powerSupply)
    {
        startPage();
        List<PowerSupply> list = powerSupplyService.selectPowerSupplyList(powerSupply);
        return getDataTable(list);
    }

    /**
     * 导出电源：功率、能效等级、模组类型参数列表
     */
    @RequiresPermissions("system:supply:export")
    @Log(title = "电源：功率、能效等级、模组类型参数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(PowerSupply powerSupply)
    {
        List<PowerSupply> list = powerSupplyService.selectPowerSupplyList(powerSupply);
        ExcelUtil<PowerSupply> util = new ExcelUtil<PowerSupply>(PowerSupply.class);
        return util.exportExcel(list, "电源：功率、能效等级、模组类型参数数据");
    }

    /**
     * 新增电源：功率、能效等级、模组类型参数
     */
    @RequiresPermissions("system:supply:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存电源：功率、能效等级、模组类型参数
     */
    @RequiresPermissions("system:supply:add")
    @Log(title = "电源：功率、能效等级、模组类型参数", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(PowerSupply powerSupply)
    {
        return toAjax(powerSupplyService.insertPowerSupply(powerSupply));
    }

    /**
     * 修改电源：功率、能效等级、模组类型参数
     */
    @RequiresPermissions("system:supply:edit")
    @GetMapping("/edit/{name}")
    public String edit(@PathVariable("name") String name, ModelMap mmap)
    {
        PowerSupply powerSupply = powerSupplyService.selectPowerSupplyByName(name);
        mmap.put("powerSupply", powerSupply);
        return prefix + "/edit";
    }

    /**
     * 修改保存电源：功率、能效等级、模组类型参数
     */
    @RequiresPermissions("system:supply:edit")
    @Log(title = "电源：功率、能效等级、模组类型参数", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(PowerSupply powerSupply)
    {
        return toAjax(powerSupplyService.updatePowerSupply(powerSupply));
    }

    /**
     * 删除电源：功率、能效等级、模组类型参数
     */
    @RequiresPermissions("system:supply:remove")
    @Log(title = "电源：功率、能效等级、模组类型参数", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(powerSupplyService.deletePowerSupplyByNames(ids));
    }
}
