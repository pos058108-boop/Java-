package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 独立显卡：显存、芯片组、长度、频率参数对象 video_card
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public class VideoCard extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 显卡型号名称 */
    @Excel(name = "显卡型号名称")
    private String name;

    /** 价格(欧元) */
    @Excel(name = "价格(欧元)")
    private BigDecimal price;

    /** 显卡芯片组 */
    @Excel(name = "显卡芯片组")
    private String chipset;

    /** 显存容量(GB) */
    @Excel(name = "显存容量(GB)")
    private Long memory;

    /** 核心主频(MHz) */
    @Excel(name = "核心主频(MHz)")
    private Long coreClock;

    /** 加速睿频(MHz) */
    @Excel(name = "加速睿频(MHz)")
    private Long boostClock;

    /** 显卡颜色 */
    @Excel(name = "显卡颜色")
    private String color;

    /** 显卡长度(mm) */
    @Excel(name = "显卡长度(mm)")
    private Long length;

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

    public void setChipset(String chipset) 
    {
        this.chipset = chipset;
    }

    public String getChipset() 
    {
        return chipset;
    }

    public void setMemory(Long memory) 
    {
        this.memory = memory;
    }

    public Long getMemory() 
    {
        return memory;
    }

    public void setCoreClock(Long coreClock) 
    {
        this.coreClock = coreClock;
    }

    public Long getCoreClock() 
    {
        return coreClock;
    }

    public void setBoostClock(Long boostClock) 
    {
        this.boostClock = boostClock;
    }

    public Long getBoostClock() 
    {
        return boostClock;
    }

    public void setColor(String color) 
    {
        this.color = color;
    }

    public String getColor() 
    {
        return color;
    }

    public void setLength(Long length) 
    {
        this.length = length;
    }

    public Long getLength() 
    {
        return length;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("name", getName())
            .append("price", getPrice())
            .append("chipset", getChipset())
            .append("memory", getMemory())
            .append("coreClock", getCoreClock())
            .append("boostClock", getBoostClock())
            .append("color", getColor())
            .append("length", getLength())
            .toString();
    }
}
