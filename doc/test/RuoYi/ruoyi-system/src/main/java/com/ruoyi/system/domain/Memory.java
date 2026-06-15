package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 台式机内存：内存频率、容量、时序参数对象 memory
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public class Memory extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 内存型号名称 */
    @Excel(name = "内存型号名称")
    private String name;

    /** 价格(欧元) */
    @Excel(name = "价格(欧元)")
    private BigDecimal price;

    /** 内存频率(MHz) */
    @Excel(name = "内存频率(MHz)")
    private Long speed;

    /** 内存模组数量 */
    @Excel(name = "内存模组数量")
    private Long modules;

    /** 每GB单价(欧元) */
    @Excel(name = "每GB单价(欧元)")
    private BigDecimal pricePerGb;

    /** 内存颜色 */
    @Excel(name = "内存颜色")
    private String color;

    /** 内存首延迟 */
    @Excel(name = "内存首延迟")
    private Long firstWordLatency;

    /** 内存CAS时序 */
    @Excel(name = "内存CAS时序")
    private Long casLatency;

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

    public void setSpeed(Long speed) 
    {
        this.speed = speed;
    }

    public Long getSpeed() 
    {
        return speed;
    }

    public void setModules(Long modules) 
    {
        this.modules = modules;
    }

    public Long getModules() 
    {
        return modules;
    }

    public void setPricePerGb(BigDecimal pricePerGb) 
    {
        this.pricePerGb = pricePerGb;
    }

    public BigDecimal getPricePerGb() 
    {
        return pricePerGb;
    }

    public void setColor(String color) 
    {
        this.color = color;
    }

    public String getColor() 
    {
        return color;
    }

    public void setFirstWordLatency(Long firstWordLatency) 
    {
        this.firstWordLatency = firstWordLatency;
    }

    public Long getFirstWordLatency() 
    {
        return firstWordLatency;
    }

    public void setCasLatency(Long casLatency) 
    {
        this.casLatency = casLatency;
    }

    public Long getCasLatency() 
    {
        return casLatency;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("name", getName())
            .append("price", getPrice())
            .append("speed", getSpeed())
            .append("modules", getModules())
            .append("pricePerGb", getPricePerGb())
            .append("color", getColor())
            .append("firstWordLatency", getFirstWordLatency())
            .append("casLatency", getCasLatency())
            .toString();
    }
}
