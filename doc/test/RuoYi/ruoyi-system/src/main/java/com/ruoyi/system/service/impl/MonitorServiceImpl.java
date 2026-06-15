package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.MonitorMapper;
import com.ruoyi.system.domain.Monitor;
import com.ruoyi.system.service.IMonitorService;
import com.ruoyi.common.core.text.Convert;

/**
 * 显示器：尺寸、分辨率、刷新率、面板参数Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Service
public class MonitorServiceImpl implements IMonitorService 
{
    @Autowired
    private MonitorMapper monitorMapper;

    /**
     * 查询显示器：尺寸、分辨率、刷新率、面板参数
     * 
     * @param name 显示器：尺寸、分辨率、刷新率、面板参数主键
     * @return 显示器：尺寸、分辨率、刷新率、面板参数
     */
    @Override
    public Monitor selectMonitorByName(String name)
    {
        return monitorMapper.selectMonitorByName(name);
    }

    /**
     * 查询显示器：尺寸、分辨率、刷新率、面板参数列表
     * 
     * @param monitor 显示器：尺寸、分辨率、刷新率、面板参数
     * @return 显示器：尺寸、分辨率、刷新率、面板参数
     */
    @Override
    public List<Monitor> selectMonitorList(Monitor monitor)
    {
        return monitorMapper.selectMonitorList(monitor);
    }

    /**
     * 新增显示器：尺寸、分辨率、刷新率、面板参数
     * 
     * @param monitor 显示器：尺寸、分辨率、刷新率、面板参数
     * @return 结果
     */
    @Override
    public int insertMonitor(Monitor monitor)
    {
        return monitorMapper.insertMonitor(monitor);
    }

    /**
     * 修改显示器：尺寸、分辨率、刷新率、面板参数
     * 
     * @param monitor 显示器：尺寸、分辨率、刷新率、面板参数
     * @return 结果
     */
    @Override
    public int updateMonitor(Monitor monitor)
    {
        return monitorMapper.updateMonitor(monitor);
    }

    /**
     * 批量删除显示器：尺寸、分辨率、刷新率、面板参数
     * 
     * @param names 需要删除的显示器：尺寸、分辨率、刷新率、面板参数主键
     * @return 结果
     */
    @Override
    public int deleteMonitorByNames(String names)
    {
        return monitorMapper.deleteMonitorByNames(Convert.toStrArray(names));
    }

    /**
     * 删除显示器：尺寸、分辨率、刷新率、面板参数信息
     * 
     * @param name 显示器：尺寸、分辨率、刷新率、面板参数主键
     * @return 结果
     */
    @Override
    public int deleteMonitorByName(String name)
    {
        return monitorMapper.deleteMonitorByName(name);
    }
}
