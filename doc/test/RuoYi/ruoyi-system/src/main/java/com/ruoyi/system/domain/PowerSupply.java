package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 电源：功率、能效等级、模组类型参数对象 power_supply
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public class PowerSupply extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 电源型号名称 */
    @Excel(name = "电源型号名称")
    private String name;

    /** 价格(欧元) */
    @Excel(name = "价格(欧元)")
    private BigDecimal price;

    /** 电源规格类型 */
    @Excel(name = "电源规格类型")
    private String type;

    /** 能效等级(80+铜牌/金牌) */
    @Excel(name = "能效等级(80+铜牌/金牌)")
    private String efficiency;

    /** 额定功率(W) */
    @Excel(name = "额定功率(W)")
    private Long wattage;

    /** 模组类型 */
    @Excel(name = "模组类型")
    private String modular;

    /** 电源颜色 */
    @Excel(name = "电源颜色")
    private String color;

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setPrice(BigDecimal price) 
    {
        this.price = price;
    }

    public BigDecimal getPrice() 
    {
        return price;
    }

    public void setType(String type) 
    {
        this.type = type;
    }

    public String getType() 
    {
        return type;
    }

    public void setEfficiency(String efficiency) 
    {
        this.efficiency = efficiency;
    }

    public String getEfficiency() 
    {
        return efficiency;
    }

    public void setWattage(Long wattage) 
    {
        this.wattage = wattage;
    }

    public Long getWattage() 
    {
        return wattage;
    }

    public void setModular(String modular) 
    {
        this.modular = modular;
    }

    public String getModular() 
    {
        return modular;
    }

    public void setColor(String color) 
    {
        this.color = color;
    }

    public String getColor() 
    {
        return color;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("name", getName())
            .append("price", getPrice())
            .append("type", getType())
            .append("efficiency", getEfficiency())
            .append("wattage", getWattage())
            .append("modular", getModular())
            .append("color", getColor())
            .toString();
    }
}
