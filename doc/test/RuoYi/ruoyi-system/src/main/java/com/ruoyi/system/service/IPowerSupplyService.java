package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.PowerSupply;

/**
 * 电源：功率、能效等级、模组类型参数Service接口
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public interface IPowerSupplyService 
{
    /**
     * 查询电源：功率、能效等级、模组类型参数
     * 
     * @param name 电源：功率、能效等级、模组类型参数主键
     * @return 电源：功率、能效等级、模组类型参数
     */
    public PowerSupply selectPowerSupplyByName(String name);

    /**
     * 查询电源：功率、能效等级、模组类型参数列表
     * 
     * @param powerSupply 电源：功率、能效等级、模组类型参数
     * @return 电源：功率、能效等级、模组类型参数集合
     */
    public List<PowerSupply> selectPowerSupplyList(PowerSupply powerSupply);

    /**
     * 新增电源：功率、能效等级、模组类型参数
     * 
     * @param powerSupply 电源：功率、能效等级、模组类型参数
     * @return 结果
     */
    public int insertPowerSupply(PowerSupply powerSupply);

    /**
     * 修改电源：功率、能效等级、模组类型参数
     * 
     * @param powerSupply 电源：功率、能效等级、模组类型参数
     * @return 结果
     */
    public int updatePowerSupply(PowerSupply powerSupply);

    /**
     * 批量删除电源：功率、能效等级、模组类型参数
     * 
     * @param names 需要删除的电源：功率、能效等级、模组类型参数主键集合
     * @return 结果
     */
    public int deletePowerSupplyByNames(String names);

    /**
     * 删除电源：功率、能效等级、模组类型参数信息
     * 
     * @param name 电源：功率、能效等级、模组类型参数主键
     * @return 结果
     */
    public int deletePowerSupplyByName(String name);
}
