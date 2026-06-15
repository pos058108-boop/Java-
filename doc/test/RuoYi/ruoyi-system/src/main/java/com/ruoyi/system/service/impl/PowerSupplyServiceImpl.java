package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.PowerSupplyMapper;
import com.ruoyi.system.domain.PowerSupply;
import com.ruoyi.system.service.IPowerSupplyService;
import com.ruoyi.common.core.text.Convert;

/**
 * 电源：功率、能效等级、模组类型参数Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Service
public class PowerSupplyServiceImpl implements IPowerSupplyService 
{
    @Autowired
    private PowerSupplyMapper powerSupplyMapper;

    /**
     * 查询电源：功率、能效等级、模组类型参数
     * 
     * @param name 电源：功率、能效等级、模组类型参数主键
     * @return 电源：功率、能效等级、模组类型参数
     */
    @Override
    public PowerSupply selectPowerSupplyByName(String name)
    {
        return powerSupplyMapper.selectPowerSupplyByName(name);
    }

    /**
     * 查询电源：功率、能效等级、模组类型参数列表
     * 
     * @param powerSupply 电源：功率、能效等级、模组类型参数
     * @return 电源：功率、能效等级、模组类型参数
     */
    @Override
    public List<PowerSupply> selectPowerSupplyList(PowerSupply powerSupply)
    {
        return powerSupplyMapper.selectPowerSupplyList(powerSupply);
    }

    /**
     * 新增电源：功率、能效等级、模组类型参数
     * 
     * @param powerSupply 电源：功率、能效等级、模组类型参数
     * @return 结果
     */
    @Override
    public int insertPowerSupply(PowerSupply powerSupply)
    {
        return powerSupplyMapper.insertPowerSupply(powerSupply);
    }

    /**
     * 修改电源：功率、能效等级、模组类型参数
     * 
     * @param powerSupply 电源：功率、能效等级、模组类型参数
     * @return 结果
     */
    @Override
    public int updatePowerSupply(PowerSupply powerSupply)
    {
        return powerSupplyMapper.updatePowerSupply(powerSupply);
    }

    /**
     * 批量删除电源：功率、能效等级、模组类型参数
     * 
     * @param names 需要删除的电源：功率、能效等级、模组类型参数主键
     * @return 结果
     */
    @Override
    public int deletePowerSupplyByNames(String names)
    {
        return powerSupplyMapper.deletePowerSupplyByNames(Convert.toStrArray(names));
    }

    /**
     * 删除电源：功率、能效等级、模组类型参数信息
     * 
     * @param name 电源：功率、能效等级、模组类型参数主键
     * @return 结果
     */
    @Override
    public int deletePowerSupplyByName(String name)
    {
        return powerSupplyMapper.deletePowerSupplyByName(name);
    }
}
