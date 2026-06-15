package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.InternalHardDriveMapper;
import com.ruoyi.system.domain.InternalHardDrive;
import com.ruoyi.system.service.IInternalHardDriveService;
import com.ruoyi.common.core.text.Convert;

/**
 * 内置硬盘：SSD/HDD容量、类型、接口参数Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Service
public class InternalHardDriveServiceImpl implements IInternalHardDriveService 
{
    @Autowired
    private InternalHardDriveMapper internalHardDriveMapper;

    /**
     * 查询内置硬盘：SSD/HDD容量、类型、接口参数
     * 
     * @param name 内置硬盘：SSD/HDD容量、类型、接口参数主键
     * @return 内置硬盘：SSD/HDD容量、类型、接口参数
     */
    @Override
    public InternalHardDrive selectInternalHardDriveByName(String name)
    {
        return internalHardDriveMapper.selectInternalHardDriveByName(name);
    }

    /**
     * 查询内置硬盘：SSD/HDD容量、类型、接口参数列表
     * 
     * @param internalHardDrive 内置硬盘：SSD/HDD容量、类型、接口参数
     * @return 内置硬盘：SSD/HDD容量、类型、接口参数
     */
    @Override
    public List<InternalHardDrive> selectInternalHardDriveList(InternalHardDrive internalHardDrive)
    {
        return internalHardDriveMapper.selectInternalHardDriveList(internalHardDrive);
    }

    /**
     * 新增内置硬盘：SSD/HDD容量、类型、接口参数
     * 
     * @param internalHardDrive 内置硬盘：SSD/HDD容量、类型、接口参数
     * @return 结果
     */
    @Override
    public int insertInternalHardDrive(InternalHardDrive internalHardDrive)
    {
        return internalHardDriveMapper.insertInternalHardDrive(internalHardDrive);
    }

    /**
     * 修改内置硬盘：SSD/HDD容量、类型、接口参数
     * 
     * @param internalHardDrive 内置硬盘：SSD/HDD容量、类型、接口参数
     * @return 结果
     */
    @Override
    public int updateInternalHardDrive(InternalHardDrive internalHardDrive)
    {
        return internalHardDriveMapper.updateInternalHardDrive(internalHardDrive);
    }

    /**
     * 批量删除内置硬盘：SSD/HDD容量、类型、接口参数
     * 
     * @param names 需要删除的内置硬盘：SSD/HDD容量、类型、接口参数主键
     * @return 结果
     */
    @Override
    public int deleteInternalHardDriveByNames(String names)
    {
        return internalHardDriveMapper.deleteInternalHardDriveByNames(Convert.toStrArray(names));
    }

    /**
     * 删除内置硬盘：SSD/HDD容量、类型、接口参数信息
     * 
     * @param name 内置硬盘：SSD/HDD容量、类型、接口参数主键
     * @return 结果
     */
    @Override
    public int deleteInternalHardDriveByName(String name)
    {
        return internalHardDriveMapper.deleteInternalHardDriveByName(name);
    }
}
