package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 机箱信息：台式机机箱规格、尺寸、颜色参数对象 case_info
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public class CaseInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 机箱型号名称 */
    @Excel(name = "机箱型号名称")
    private String name;

    /** 价格(欧元) */
    @Excel(name = "价格(欧元)")
    private BigDecimal price;

    /** 机箱版型(ATX/MicroATX/Mini ITX) */
    @Excel(name = "机箱版型(ATX/MicroATX/Mini ITX)")
    private String type;

    /** 机箱颜色 */
    @Excel(name = "机箱颜色")
    private String color;

    /** 适配电源规格 */
    @Excel(name = "适配电源规格")
    private String psu;

    /** 侧板类型(钢化玻璃/亚克力) */
    @Excel(name = "侧板类型(钢化玻璃/亚克力)")
    private String sidePanel;

    /** 机箱外部体积 */
    @Excel(name = "机箱外部体积")
    private BigDecimal externalVolume;

    /** 3.5英寸硬盘位数量 */
    @Excel(name = "3.5英寸硬盘位数量")
    private Long internal35Bays;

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

    public void setColor(String color) 
    {
        this.color = color;
    }

    public String getColor() 
    {
        return color;
    }

    public void setPsu(String psu) 
    {
        this.psu = psu;
    }

    public String getPsu() 
    {
        return psu;
    }

    public void setSidePanel(String sidePanel) 
    {
        this.sidePanel = sidePanel;
    }

    public String getSidePanel() 
    {
        return sidePanel;
    }

    public void setExternalVolume(BigDecimal externalVolume) 
    {
        this.externalVolume = externalVolume;
    }

    public BigDecimal getExternalVolume() 
    {
        return externalVolume;
    }

    public void setInternal35Bays(Long internal35Bays) 
    {
        this.internal35Bays = internal35Bays;
    }

    public Long getInternal35Bays() 
    {
        return internal35Bays;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("name", getName())
            .append("price", getPrice())
            .append("type", getType())
            .append("color", getColor())
            .append("psu", getPsu())
            .append("sidePanel", getSidePanel())
            .append("externalVolume", getExternalVolume())
            .append("internal35Bays", getInternal35Bays())
            .toString();
    }
}
