package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Memory;

/**
 * 台式机内存：内存频率、容量、时序参数Mapper接口
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public interface MemoryMapper 
{
    /**
     * 查询台式机内存：内存频率、容量、时序参数
     * 
     * @param name 台式机内存：内存频率、容量、时序参数主键
     * @return 台式机内存：内存频率、容量、时序参数
     */
    public Memory selectMemoryByName(String name);

    /**
     * 查询台式机内存：内存频率、容量、时序参数列表
     * 
     * @param memory 台式机内存：内存频率、容量、时序参数
     * @return 台式机内存：内存频率、容量、时序参数集合
     */
    public List<Memory> selectMemoryList(Memory memory);

    /**
     * 新增台式机内存：内存频率、容量、时序参数
     * 
     * @param memory 台式机内存：内存频率、容量、时序参数
     * @return 结果
     */
    public int insertMemory(Memory memory);

    /**
     * 修改台式机内存：内存频率、容量、时序参数
     * 
     * @param memory 台式机内存：内存频率、容量、时序参数
     * @return 结果
     */
    public int updateMemory(Memory memory);

    /**
     * 删除台式机内存：内存频率、容量、时序参数
     * 
     * @param name 台式机内存：内存频率、容量、时序参数主键
     * @return 结果
     */
    public int deleteMemoryByName(String name);

    /**
     * 批量删除台式机内存：内存频率、容量、时序参数
     * 
     * @param names 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMemoryByNames(String[] names);
}
