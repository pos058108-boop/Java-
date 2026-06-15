package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Cpu1;

/**
 * CPU处理器：台式机CPU核心、主频、功耗参数Service接口
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public interface ICpu1Service 
{
    /**
     * 查询CPU处理器：台式机CPU核心、主频、功耗参数
     * 
     * @param name CPU处理器：台式机CPU核心、主频、功耗参数主键
     * @return CPU处理器：台式机CPU核心、主频、功耗参数
     */
    public Cpu1 selectCpu1ByName(String name);

    /**
     * 查询CPU处理器：台式机CPU核心、主频、功耗参数列表
     * 
     * @param cpu1 CPU处理器：台式机CPU核心、主频、功耗参数
     * @return CPU处理器：台式机CPU核心、主频、功耗参数集合
     */
    public List<Cpu1> selectCpu1List(Cpu1 cpu1);

    /**
     * 新增CPU处理器：台式机CPU核心、主频、功耗参数
     * 
     * @param cpu1 CPU处理器：台式机CPU核心、主频、功耗参数
     * @return 结果
     */
    public int insertCpu1(Cpu1 cpu1);

    /**
     * 修改CPU处理器：台式机CPU核心、主频、功耗参数
     * 
     * @param cpu1 CPU处理器：台式机CPU核心、主频、功耗参数
     * @return 结果
     */
    public int updateCpu1(Cpu1 cpu1);

    /**
     * 批量删除CPU处理器：台式机CPU核心、主频、功耗参数
     * 
     * @param names 需要删除的CPU处理器：台式机CPU核心、主频、功耗参数主键集合
     * @return 结果
     */
    public int deleteCpu1ByNames(String names);

    /**
     * 删除CPU处理器：台式机CPU核心、主频、功耗参数信息
     * 
     * @param name CPU处理器：台式机CPU核心、主频、功耗参数主键
     * @return 结果
     */
    public int deleteCpu1ByName(String name);
}
