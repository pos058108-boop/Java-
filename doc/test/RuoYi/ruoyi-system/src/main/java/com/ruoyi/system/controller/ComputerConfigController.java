package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ShiroUtils;
import com.ruoyi.system.domain.ComputerConfig;
import com.ruoyi.system.service.IComputerConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/system/computer/config")
public class ComputerConfigController extends BaseController {

    @Autowired
    private IComputerConfigService computerConfigService;

    @GetMapping("/select")
    public String select() {
        return "system/config/select";
    }

    @GetMapping()
    public String list() {
        return "system/config/list";
    }

    @GetMapping("/list")
    @ResponseBody
    public TableDataInfo getList(ComputerConfig computerConfig) {
        startPage();
        List<ComputerConfig> list = computerConfigService.selectComputerConfigList(computerConfig);
        return getDataTable(list);
    }

    @GetMapping("/{configId}")
    @ResponseBody
    public AjaxResult getInfo(@PathVariable("configId") Long configId) {
        // 注意：这里的方法名是 selectComputerConfigById，不是 selectComputerConfigByConfigId
        return success(computerConfigService.selectComputerConfigById(configId));
    }

    @Log(title = "电脑配置单", businessType = BusinessType.INSERT)
    @PostMapping
    @ResponseBody
    public AjaxResult add(@RequestBody ComputerConfig computerConfig) {
        computerConfig.setUserId(ShiroUtils.getUserId());
        computerConfig.setUserName(ShiroUtils.getLoginName());
        return toAjax(computerConfigService.insertComputerConfig(computerConfig));
    }

    @Log(title = "电脑配置单", businessType = BusinessType.UPDATE)
    @PutMapping
    @ResponseBody
    public AjaxResult edit(@RequestBody ComputerConfig computerConfig) {
        return toAjax(computerConfigService.updateComputerConfig(computerConfig));
    }

    @Log(title = "电脑配置单", businessType = BusinessType.DELETE)
    @DeleteMapping("/{configIds}")
    @ResponseBody
    public AjaxResult remove(@PathVariable String[] configIds) {
        return toAjax(computerConfigService.deleteComputerConfigByIds(configIds));
    }
}