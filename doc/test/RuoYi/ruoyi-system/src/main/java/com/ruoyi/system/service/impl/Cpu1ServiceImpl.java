package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.Cpu1Mapper;
import com.ruoyi.system.domain.Cpu1;
import com.ruoyi.system.service.ICpu1Service;
import com.ruoyi.common.core.text.Convert;

/**
 * CPU处理器：台式机CPU核心、主频、功耗参数Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Service
public class Cpu1ServiceImpl implements ICpu1Service 
{
    @Autowired
    private Cpu1Mapper cpu1Mapper;

    /**
     * 查询CPU处理器：台式机CPU核心、主频、功耗参数
     * 
     * @param name CPU处理器：台式机CPU核心、主频、功耗参数主键
     * @return CPU处理器：台式机CPU核心、主频、功耗参数
     */
    @Override
    public Cpu1 selectCpu1ByName(String name)
    {
        return cpu1Mapper.selectCpu1ByName(name);
    }

    /**
     * 查询CPU处理器：台式机CPU核心、主频、功耗参数列表
     * 
     * @param cpu1 CPU处理器：台式机CPU核心、主频、功耗参数
     * @return CPU处理器：台式机CPU核心、主频、功耗参数
     */
    @Override
    public List<Cpu1> selectCpu1List(Cpu1 cpu1)
    {
        return cpu1Mapper.selectCpu1List(cpu1);
    }

    /**
     * 新增CPU处理器：台式机CPU核心、主频、功耗参数
     * 
     * @param cpu1 CPU处理器：台式机CPU核心、主频、功耗参数
     * @return 结果
     */
    @Override
    public int insertCpu1(Cpu1 cpu1)
    {
        return cpu1Mapper.insertCpu1(cpu1);
    }

    /**
     * 修改CPU处理器：台式机CPU核心、主频、功耗参数
     * 
     * @param cpu1 CPU处理器：台式机CPU核心、主频、功耗参数
     * @return 结果
     */
    @Override
    public int updateCpu1(Cpu1 cpu1)
    {
        return cpu1Mapper.updateCpu1(cpu1);
    }

    /**
     * 批量删除CPU处理器：台式机CPU核心、主频、功耗参数
     * 
     * @param names 需要删除的CPU处理器：台式机CPU核心、主频、功耗参数主键
     * @return 结果
     */
    @Override
    public int deleteCpu1ByNames(String names)
    {
        return cpu1Mapper.deleteCpu1ByNames(Convert.toStrArray(names));
    }

    /**
     * 删除CPU处理器：台式机CPU核心、主频、功耗参数信息
     * 
     * @param name CPU处理器：台式机CPU核心、主频、功耗参数主键
     * @return 结果
     */
    @Override
    public int deleteCpu1ByName(String name)
    {
        return cpu1Mapper.deleteCpu1ByName(name);
    }
}
