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
import com.ruoyi.system.domain.CaseInfo;
import com.ruoyi.system.service.ICaseInfoService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 机箱信息：台式机机箱规格、尺寸、颜色参数Controller
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Controller
@RequestMapping("/system/info")
public class CaseInfoController extends BaseController
{
    private String prefix = "system/info";

    @Autowired
    private ICaseInfoService caseInfoService;

    @RequiresPermissions("system:info:view")
    @GetMapping()
    public String info()
    {
        return prefix + "/info";
    }

    /**
     * 查询机箱信息：台式机机箱规格、尺寸、颜色参数列表
     */
    @RequiresPermissions("system:info:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(CaseInfo caseInfo)
    {
        startPage();
        List<CaseInfo> list = caseInfoService.selectCaseInfoList(caseInfo);
        return getDataTable(list);
    }

    /**
     * 导出机箱信息：台式机机箱规格、尺寸、颜色参数列表
     */
    @RequiresPermissions("system:info:export")
    @Log(title = "机箱信息：台式机机箱规格、尺寸、颜色参数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(CaseInfo caseInfo)
    {
        List<CaseInfo> list = caseInfoService.selectCaseInfoList(caseInfo);
        ExcelUtil<CaseInfo> util = new ExcelUtil<CaseInfo>(CaseInfo.class);
        return util.exportExcel(list, "机箱信息：台式机机箱规格、尺寸、颜色参数数据");
    }

    /**
     * 新增机箱信息：台式机机箱规格、尺寸、颜色参数
     */
    @RequiresPermissions("system:info:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存机箱信息：台式机机箱规格、尺寸、颜色参数
     */
    @RequiresPermissions("system:info:add")
    @Log(title = "机箱信息：台式机机箱规格、尺寸、颜色参数", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(CaseInfo caseInfo)
    {
        return toAjax(caseInfoService.insertCaseInfo(caseInfo));
    }

    /**
     * 修改机箱信息：台式机机箱规格、尺寸、颜色参数
     */
    @RequiresPermissions("system:info:edit")
    @GetMapping("/edit/{name}")
    public String edit(@PathVariable("name") String name, ModelMap mmap)
    {
        CaseInfo caseInfo = caseInfoService.selectCaseInfoByName(name);
        mmap.put("caseInfo", caseInfo);
        return prefix + "/edit";
    }

    /**
     * 修改保存机箱信息：台式机机箱规格、尺寸、颜色参数
     */
    @RequiresPermissions("system:info:edit")
    @Log(title = "机箱信息：台式机机箱规格、尺寸、颜色参数", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(CaseInfo caseInfo)
    {
        return toAjax(caseInfoService.updateCaseInfo(caseInfo));
    }

    /**
     * 删除机箱信息：台式机机箱规格、尺寸、颜色参数
     */
    @RequiresPermissions("system:info:remove")
    @Log(title = "机箱信息：台式机机箱规格、尺寸、颜色参数", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(caseInfoService.deleteCaseInfoByNames(ids));
    }
}
