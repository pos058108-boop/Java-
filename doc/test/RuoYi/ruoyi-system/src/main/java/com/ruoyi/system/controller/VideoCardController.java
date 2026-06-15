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
import com.ruoyi.system.domain.VideoCard;
import com.ruoyi.system.service.IVideoCardService;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 独立显卡：显存、芯片组、长度、频率参数Controller
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Controller
@RequestMapping("/system/card")
public class VideoCardController extends BaseController
{
    private String prefix = "system/card";

    @Autowired
    private IVideoCardService videoCardService;

    @RequiresPermissions("system:card:view")
    @GetMapping()
    public String card()
    {
        return prefix + "/card";
    }

    /**
     * 查询独立显卡：显存、芯片组、长度、频率参数列表
     */
    @RequiresPermissions("system:card:list")
    @PostMapping("/list")
    @ResponseBody
    public TableDataInfo list(VideoCard videoCard)
    {
        startPage();
        List<VideoCard> list = videoCardService.selectVideoCardList(videoCard);
        return getDataTable(list);
    }

    /**
     * 导出独立显卡：显存、芯片组、长度、频率参数列表
     */
    @RequiresPermissions("system:card:export")
    @Log(title = "独立显卡：显存、芯片组、长度、频率参数", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    @ResponseBody
    public AjaxResult export(VideoCard videoCard)
    {
        List<VideoCard> list = videoCardService.selectVideoCardList(videoCard);
        ExcelUtil<VideoCard> util = new ExcelUtil<VideoCard>(VideoCard.class);
        return util.exportExcel(list, "独立显卡：显存、芯片组、长度、频率参数数据");
    }

    /**
     * 新增独立显卡：显存、芯片组、长度、频率参数
     */
    @RequiresPermissions("system:card:add")
    @GetMapping("/add")
    public String add()
    {
        return prefix + "/add";
    }

    /**
     * 新增保存独立显卡：显存、芯片组、长度、频率参数
     */
    @RequiresPermissions("system:card:add")
    @Log(title = "独立显卡：显存、芯片组、长度、频率参数", businessType = BusinessType.INSERT)
    @PostMapping("/add")
    @ResponseBody
    public AjaxResult addSave(VideoCard videoCard)
    {
        return toAjax(videoCardService.insertVideoCard(videoCard));
    }

    /**
     * 修改独立显卡：显存、芯片组、长度、频率参数
     */
    @RequiresPermissions("system:card:edit")
    @GetMapping("/edit/{name}")
    public String edit(@PathVariable("name") String name, ModelMap mmap)
    {
        VideoCard videoCard = videoCardService.selectVideoCardByName(name);
        mmap.put("videoCard", videoCard);
        return prefix + "/edit";
    }

    /**
     * 修改保存独立显卡：显存、芯片组、长度、频率参数
     */
    @RequiresPermissions("system:card:edit")
    @Log(title = "独立显卡：显存、芯片组、长度、频率参数", businessType = BusinessType.UPDATE)
    @PostMapping("/edit")
    @ResponseBody
    public AjaxResult editSave(VideoCard videoCard)
    {
        return toAjax(videoCardService.updateVideoCard(videoCard));
    }

    /**
     * 删除独立显卡：显存、芯片组、长度、频率参数
     */
    @RequiresPermissions("system:card:remove")
    @Log(title = "独立显卡：显存、芯片组、长度、频率参数", businessType = BusinessType.DELETE)
    @PostMapping( "/remove")
    @ResponseBody
    public AjaxResult remove(String ids)
    {
        return toAjax(videoCardService.deleteVideoCardByNames(ids));
    }
}
