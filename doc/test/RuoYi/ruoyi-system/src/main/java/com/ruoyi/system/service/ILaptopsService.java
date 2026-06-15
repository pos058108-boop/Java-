package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Laptops;

/**
 * 笔记本电脑Service接口
 * 
 * @author ruoyi
 * @date 2026-06-05
 */
public interface ILaptopsService 
{
    /**
     * 查询笔记本电脑
     * 
     * @param Manufacturer 笔记本电脑主键
     * @return 笔记本电脑
     */
    public Laptops selectLaptopsByManufacturer(String Manufacturer);

    /**
     * 查询笔记本电脑列表
     * 
     * @param laptops 笔记本电脑
     * @return 笔记本电脑集合
     */
    public List<Laptops> selectLaptopsList(Laptops laptops);

    /**
     * 新增笔记本电脑
     * 
     * @param laptops 笔记本电脑
     * @return 结果
     */
    public int insertLaptops(Laptops laptops);

    /**
     * 修改笔记本电脑
     * 
     * @param laptops 笔记本电脑
     * @return 结果
     */
    public int updateLaptops(Laptops laptops);

    /**
     * 批量删除笔记本电脑
     * 
     * @param Manufacturers 需要删除的笔记本电脑主键集合
     * @return 结果
     */
    public int deleteLaptopsByManufacturers(String Manufacturers);

    /**
     * 删除笔记本电脑信息
     * 
     * @param Manufacturer 笔记本电脑主键
     * @return 结果
     */
    public int deleteLaptopsByManufacturer(String Manufacturer);
}
