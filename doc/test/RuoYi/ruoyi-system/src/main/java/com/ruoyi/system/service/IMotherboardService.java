package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Motherboard;

/**
 * 主板：CPU插槽、版型、支持内存、颜色参数Service接口
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public interface IMotherboardService 
{
    /**
     * 查询主板：CPU插槽、版型、支持内存、颜色参数
     * 
     * @param name 主板：CPU插槽、版型、支持内存、颜色参数主键
     * @return 主板：CPU插槽、版型、支持内存、颜色参数
     */
    public Motherboard selectMotherboardByName(String name);

    /**
     * 查询主板：CPU插槽、版型、支持内存、颜色参数列表
     * 
     * @param motherboard 主板：CPU插槽、版型、支持内存、颜色参数
     * @return 主板：CPU插槽、版型、支持内存、颜色参数集合
     */
    public List<Motherboard> selectMotherboardList(Motherboard motherboard);

    /**
     * 新增主板：CPU插槽、版型、支持内存、颜色参数
     * 
     * @param motherboard 主板：CPU插槽、版型、支持内存、颜色参数
     * @return 结果
     */
    public int insertMotherboard(Motherboard motherboard);

    /**
     * 修改主板：CPU插槽、版型、支持内存、颜色参数
     * 
     * @param motherboard 主板：CPU插槽、版型、支持内存、颜色参数
     * @return 结果
     */
    public int updateMotherboard(Motherboard motherboard);

    /**
     * 批量删除主板：CPU插槽、版型、支持内存、颜色参数
     * 
     * @param names 需要删除的主板：CPU插槽、版型、支持内存、颜色参数主键集合
     * @return 结果
     */
    public int deleteMotherboardByNames(String names);

    /**
     * 删除主板：CPU插槽、版型、支持内存、颜色参数信息
     * 
     * @param name 主板：CPU插槽、版型、支持内存、颜色参数主键
     * @return 结果
     */
    public int deleteMotherboardByName(String name);
}
