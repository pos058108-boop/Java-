package com.ruoyi.web.controller.system;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/system/hardware")
public class HardwareDataController extends BaseController {

    @Autowired
    private com.ruoyi.system.mapper.Cpu1Mapper cpuMapper;
    @Autowired
    private com.ruoyi.system.mapper.MotherboardMapper motherboardMapper;
    @Autowired
    private com.ruoyi.system.mapper.MemoryMapper memoryMapper;
    @Autowired
    private com.ruoyi.system.mapper.InternalHardDriveMapper harddiskMapper;
    @Autowired
    private com.ruoyi.system.mapper.VideoCardMapper gpuMapper;
    @Autowired
    private com.ruoyi.system.mapper.MonitorMapper monitorMapper;

    @GetMapping("/listAll")
    @ResponseBody
    public AjaxResult listAllHardware() {
        Map<String, List> result = new HashMap<>();
        result.put("cpuList", cpuMapper.selectCpu1List(null));
        result.put("motherboardList", motherboardMapper.selectMotherboardList(null));
        result.put("memoryList", memoryMapper.selectMemoryList(null));
        result.put("harddiskList", harddiskMapper.selectInternalHardDriveList(null));
        result.put("gpuList", gpuMapper.selectVideoCardList(null));
        result.put("monitorList", monitorMapper.selectMonitorList(null));
        return success(result);
    }
}