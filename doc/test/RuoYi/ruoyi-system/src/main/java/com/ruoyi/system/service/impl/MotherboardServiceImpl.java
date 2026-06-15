package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.MotherboardMapper;
import com.ruoyi.system.domain.Motherboard;
import com.ruoyi.system.service.IMotherboardService;
import com.ruoyi.common.core.text.Convert;

/**
 * 主板：CPU插槽、版型、支持内存、颜色参数Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Service
public class MotherboardServiceImpl implements IMotherboardService 
{
    @Autowired
    private MotherboardMapper motherboardMapper;

    /**
     * 查询主板：CPU插槽、版型、支持内存、颜色参数
     * 
     * @param name 主板：CPU插槽、版型、支持内存、颜色参数主键
     * @return 主板：CPU插槽、版型、支持内存、颜色参数
     */
    @Override
    public Motherboard selectMotherboardByName(String name)
    {
        return motherboardMapper.selectMotherboardByName(name);
    }

    /**
     * 查询主板：CPU插槽、版型、支持内存、颜色参数列表
     * 
     * @param motherboard 主板：CPU插槽、版型、支持内存、颜色参数
     * @return 主板：CPU插槽、版型、支持内存、颜色参数
     */
    @Override
    public List<Motherboard> selectMotherboardList(Motherboard motherboard)
    {
        return motherboardMapper.selectMotherboardList(motherboard);
    }

    /**
     * 新增主板：CPU插槽、版型、支持内存、颜色参数
     * 
     * @param motherboard 主板：CPU插槽、版型、支持内存、颜色参数
     * @return 结果
     */
    @Override
    public int insertMotherboard(Motherboard motherboard)
    {
        return motherboardMapper.insertMotherboard(motherboard);
    }

    /**
     * 修改主板：CPU插槽、版型、支持内存、颜色参数
     * 
     * @param motherboard 主板：CPU插槽、版型、支持内存、颜色参数
     * @return 结果
     */
    @Override
    public int updateMotherboard(Motherboard motherboard)
    {
        return motherboardMapper.updateMotherboard(motherboard);
    }

    /**
     * 批量删除主板：CPU插槽、版型、支持内存、颜色参数
     * 
     * @param names 需要删除的主板：CPU插槽、版型、支持内存、颜色参数主键
     * @return 结果
     */
    @Override
    public int deleteMotherboardByNames(String names)
    {
        return motherboardMapper.deleteMotherboardByNames(Convert.toStrArray(names));
    }

    /**
     * 删除主板：CPU插槽、版型、支持内存、颜色参数信息
     * 
     * @param name 主板：CPU插槽、版型、支持内存、颜色参数主键
     * @return 结果
     */
    @Override
    public int deleteMotherboardByName(String name)
    {
        return motherboardMapper.deleteMotherboardByName(name);
    }
}
