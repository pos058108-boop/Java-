package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.MemoryMapper;
import com.ruoyi.system.domain.Memory;
import com.ruoyi.system.service.IMemoryService;
import com.ruoyi.common.core.text.Convert;

/**
 * 台式机内存：内存频率、容量、时序参数Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Service
public class MemoryServiceImpl implements IMemoryService 
{
    @Autowired
    private MemoryMapper memoryMapper;

    /**
     * 查询台式机内存：内存频率、容量、时序参数
     * 
     * @param name 台式机内存：内存频率、容量、时序参数主键
     * @return 台式机内存：内存频率、容量、时序参数
     */
    @Override
    public Memory selectMemoryByName(String name)
    {
        return memoryMapper.selectMemoryByName(name);
    }

    /**
     * 查询台式机内存：内存频率、容量、时序参数列表
     * 
     * @param memory 台式机内存：内存频率、容量、时序参数
     * @return 台式机内存：内存频率、容量、时序参数
     */
    @Override
    public List<Memory> selectMemoryList(Memory memory)
    {
        return memoryMapper.selectMemoryList(memory);
    }

    /**
     * 新增台式机内存：内存频率、容量、时序参数
     * 
     * @param memory 台式机内存：内存频率、容量、时序参数
     * @return 结果
     */
    @Override
    public int insertMemory(Memory memory)
    {
        return memoryMapper.insertMemory(memory);
    }

    /**
     * 修改台式机内存：内存频率、容量、时序参数
     * 
     * @param memory 台式机内存：内存频率、容量、时序参数
     * @return 结果
     */
    @Override
    public int updateMemory(Memory memory)
    {
        return memoryMapper.updateMemory(memory);
    }

    /**
     * 批量删除台式机内存：内存频率、容量、时序参数
     * 
     * @param names 需要删除的台式机内存：内存频率、容量、时序参数主键
     * @return 结果
     */
    @Override
    public int deleteMemoryByNames(String names)
    {
        return memoryMapper.deleteMemoryByNames(Convert.toStrArray(names));
    }

    /**
     * 删除台式机内存：内存频率、容量、时序参数信息
     * 
     * @param name 台式机内存：内存频率、容量、时序参数主键
     * @return 结果
     */
    @Override
    public int deleteMemoryByName(String name)
    {
        return memoryMapper.deleteMemoryByName(name);
    }
}
