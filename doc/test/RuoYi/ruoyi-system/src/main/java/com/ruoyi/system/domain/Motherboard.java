package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 主板：CPU插槽、版型、支持内存、颜色参数对象 motherboard
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public class Motherboard extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主板型号名称 */
    @Excel(name = "主板型号名称")
    private String name;

    /** 价格(欧元) */
    @Excel(name = "价格(欧元)")
    private BigDecimal price;

    /** CPU插槽类型 */
    @Excel(name = "CPU插槽类型")
    private String socket;

    /** 主板版型 */
    @Excel(name = "主板版型")
    private String formFactor;

    /** 最大支持内存(GB) */
    @Excel(name = "最大支持内存(GB)")
    private Long maxMemory;

    /** 内存插槽数量 */
    @Excel(name = "内存插槽数量")
    private Long memorySlots;

    /** 主板颜色 */
    @Excel(name = "主板颜色")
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

    public void setSocket(String socket) 
    {
        this.socket = socket;
    }

    public String getSocket() 
    {
        return socket;
    }

    public void setFormFactor(String formFactor) 
    {
        this.formFactor = formFactor;
    }

    public String getFormFactor() 
    {
        return formFactor;
    }

    public void setMaxMemory(Long maxMemory) 
    {
        this.maxMemory = maxMemory;
    }

    public Long getMaxMemory() 
    {
        return maxMemory;
    }

    public void setMemorySlots(Long memorySlots) 
    {
        this.memorySlots = memorySlots;
    }

    public Long getMemorySlots() 
    {
        return memorySlots;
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
            .append("socket", getSocket())
            .append("formFactor", getFormFactor())
            .append("maxMemory", getMaxMemory())
            .append("memorySlots", getMemorySlots())
            .append("color", getColor())
            .toString();
    }
}
