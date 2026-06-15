package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Monitor;

/**
 * 显示器：尺寸、分辨率、刷新率、面板参数Mapper接口
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public interface MonitorMapper 
{
    /**
     * 查询显示器：尺寸、分辨率、刷新率、面板参数
     * 
     * @param name 显示器：尺寸、分辨率、刷新率、面板参数主键
     * @return 显示器：尺寸、分辨率、刷新率、面板参数
     */
    public Monitor selectMonitorByName(String name);

    /**
     * 查询显示器：尺寸、分辨率、刷新率、面板参数列表
     * 
     * @param monitor 显示器：尺寸、分辨率、刷新率、面板参数
     * @return 显示器：尺寸、分辨率、刷新率、面板参数集合
     */
    public List<Monitor> selectMonitorList(Monitor monitor);

    /**
     * 新增显示器：尺寸、分辨率、刷新率、面板参数
     * 
     * @param monitor 显示器：尺寸、分辨率、刷新率、面板参数
     * @return 结果
     */
    public int insertMonitor(Monitor monitor);

    /**
     * 修改显示器：尺寸、分辨率、刷新率、面板参数
     * 
     * @param monitor 显示器：尺寸、分辨率、刷新率、面板参数
     * @return 结果
     */
    public int updateMonitor(Monitor monitor);

    /**
     * 删除显示器：尺寸、分辨率、刷新率、面板参数
     * 
     * @param name 显示器：尺寸、分辨率、刷新率、面板参数主键
     * @return 结果
     */
    public int deleteMonitorByName(String name);

    /**
     * 批量删除显示器：尺寸、分辨率、刷新率、面板参数
     * 
     * @param names 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMonitorByNames(String[] names);
}
