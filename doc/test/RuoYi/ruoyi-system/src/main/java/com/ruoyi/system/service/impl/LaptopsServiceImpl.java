package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.LaptopsMapper;
import com.ruoyi.system.domain.Laptops;
import com.ruoyi.system.service.ILaptopsService;
import com.ruoyi.common.core.text.Convert;

/**
 * 笔记本电脑Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-06-05
 */
@Service
public class LaptopsServiceImpl implements ILaptopsService 
{
    @Autowired
    private LaptopsMapper laptopsMapper;

    /**
     * 查询笔记本电脑
     * 
     * @param Manufacturer 笔记本电脑主键
     * @return 笔记本电脑
     */
    @Override
    public Laptops selectLaptopsByManufacturer(String Manufacturer)
    {
        return laptopsMapper.selectLaptopsByManufacturer(Manufacturer);
    }

    /**
     * 查询笔记本电脑列表
     * 
     * @param laptops 笔记本电脑
     * @return 笔记本电脑
     */
    @Override
    public List<Laptops> selectLaptopsList(Laptops laptops)
    {
        return laptopsMapper.selectLaptopsList(laptops);
    }

    /**
     * 新增笔记本电脑
     * 
     * @param laptops 笔记本电脑
     * @return 结果
     */
    @Override
    public int insertLaptops(Laptops laptops)
    {
        return laptopsMapper.insertLaptops(laptops);
    }

    /**
     * 修改笔记本电脑
     * 
     * @param laptops 笔记本电脑
     * @return 结果
     */
    @Override
    public int updateLaptops(Laptops laptops)
    {
        return laptopsMapper.updateLaptops(laptops);
    }

    /**
     * 批量删除笔记本电脑
     * 
     * @param Manufacturers 需要删除的笔记本电脑主键
     * @return 结果
     */
    @Override
    public int deleteLaptopsByManufacturers(String Manufacturers)
    {
        return laptopsMapper.deleteLaptopsByManufacturers(Convert.toStrArray(Manufacturers));
    }

    /**
     * 删除笔记本电脑信息
     * 
     * @param Manufacturer 笔记本电脑主键
     * @return 结果
     */
    @Override
    public int deleteLaptopsByManufacturer(String Manufacturer)
    {
        return laptopsMapper.deleteLaptopsByManufacturer(Manufacturer);
    }
}
