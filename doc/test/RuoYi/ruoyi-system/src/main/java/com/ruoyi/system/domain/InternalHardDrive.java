package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 内置硬盘：SSD/HDD容量、类型、接口参数对象 internal_hard_drive
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public class InternalHardDrive extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 硬盘型号名称 */
    @Excel(name = "硬盘型号名称")
    private String name;

    /** 价格(欧元) */
    @Excel(name = "价格(欧元)")
    private BigDecimal price;

    /** 硬盘容量(GB) */
    @Excel(name = "硬盘容量(GB)")
    private Long capacity;

    /** 每GB单价(欧元) */
    @Excel(name = "每GB单价(欧元)")
    private BigDecimal pricePerGb;

    /** 硬盘类型(SSD/HDD) */
    @Excel(name = "硬盘类型(SSD/HDD)")
    private String type;

    /** 硬盘缓存(MB) */
    @Excel(name = "硬盘缓存(MB)")
    private Long cache;

    /** 硬盘尺寸规格 */
    @Excel(name = "硬盘尺寸规格")
    private String formFactor;


    @Excel(name = "硬盘接口类型")
    private String interface1;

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

    public void setCapacity(Long capacity) 
    {
        this.capacity = capacity;
    }

    public Long getCapacity() 
    {
        return capacity;
    }

    public void setPricePerGb(BigDecimal pricePerGb) 
    {
        this.pricePerGb = pricePerGb;
    }

    public BigDecimal getPricePerGb() 
    {
        return pricePerGb;
    }

    public void setType(String type) 
    {
        this.type = type;
    }

    public String getType() 
    {
        return type;
    }

    public void setCache(Long cache) 
    {
        this.cache = cache;
    }

    public Long getCache() 
    {
        return cache;
    }

    public void setFormFactor(String formFactor) 
    {
        this.formFactor = formFactor;
    }

    public String getFormFactor() 
    {
        return formFactor;
    }

    public void setInterface(String interface1)
    {
        this.interface1 = interface1;
    }

    public String getInterface() 
    {
        return interface1;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("name", getName())
            .append("price", getPrice())
            .append("capacity", getCapacity())
            .append("pricePerGb", getPricePerGb())
            .append("type", getType())
            .append("cache", getCache())
            .append("formFactor", getFormFactor())
            .append("interface", getInterface())
            .toString();
    }
}
