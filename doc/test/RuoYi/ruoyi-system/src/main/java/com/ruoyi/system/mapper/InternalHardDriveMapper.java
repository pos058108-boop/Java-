package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.InternalHardDrive;

/**
 * 内置硬盘：SSD/HDD容量、类型、接口参数Mapper接口
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public interface InternalHardDriveMapper 
{
    /**
     * 查询内置硬盘：SSD/HDD容量、类型、接口参数
     * 
     * @param name 内置硬盘：SSD/HDD容量、类型、接口参数主键
     * @return 内置硬盘：SSD/HDD容量、类型、接口参数
     */
    public InternalHardDrive selectInternalHardDriveByName(String name);

    /**
     * 查询内置硬盘：SSD/HDD容量、类型、接口参数列表
     * 
     * @param internalHardDrive 内置硬盘：SSD/HDD容量、类型、接口参数
     * @return 内置硬盘：SSD/HDD容量、类型、接口参数集合
     */
    public List<InternalHardDrive> selectInternalHardDriveList(InternalHardDrive internalHardDrive);

    /**
     * 新增内置硬盘：SSD/HDD容量、类型、接口参数
     * 
     * @param internalHardDrive 内置硬盘：SSD/HDD容量、类型、接口参数
     * @return 结果
     */
    public int insertInternalHardDrive(InternalHardDrive internalHardDrive);

    /**
     * 修改内置硬盘：SSD/HDD容量、类型、接口参数
     * 
     * @param internalHardDrive 内置硬盘：SSD/HDD容量、类型、接口参数
     * @return 结果
     */
    public int updateInternalHardDrive(InternalHardDrive internalHardDrive);

    /**
     * 删除内置硬盘：SSD/HDD容量、类型、接口参数
     * 
     * @param name 内置硬盘：SSD/HDD容量、类型、接口参数主键
     * @return 结果
     */
    public int deleteInternalHardDriveByName(String name);

    /**
     * 批量删除内置硬盘：SSD/HDD容量、类型、接口参数
     * 
     * @param names 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteInternalHardDriveByNames(String[] names);
}
