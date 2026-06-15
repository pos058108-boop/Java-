package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Monitor;

/**
 * 显示器：尺寸、分辨率、刷新率、面板参数Service接口
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public interface IMonitorService 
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
     * 批量删除显示器：尺寸、分辨率、刷新率、面板参数
     * 
     * @param names 需要删除的显示器：尺寸、分辨率、刷新率、面板参数主键集合
     * @return 结果
     */
    public int deleteMonitorByNames(String names);

    /**
     * 删除显示器：尺寸、分辨率、刷新率、面板参数信息
     * 
     * @param name 显示器：尺寸、分辨率、刷新率、面板参数主键
     * @return 结果
     */
    public int deleteMonitorByName(String name);
}
