package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 显示器：尺寸、分辨率、刷新率、面板参数对象 monitor
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public class Monitor extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 显示器型号名称 */
    @Excel(name = "显示器型号名称")
    private String name;

    /** 价格(欧元) */
    @Excel(name = "价格(欧元)")
    private BigDecimal price;

    /** 屏幕尺寸(英寸) */
    @Excel(name = "屏幕尺寸(英寸)")
    private BigDecimal screenSize;

    /** 屏幕分辨率总像素 */
    @Excel(name = "屏幕分辨率总像素")
    private Long resolution;

    /** 刷新率(Hz) */
    @Excel(name = "刷新率(Hz)")
    private Long refreshRate;

    /** 响应时间(ms) */
    @Excel(name = "响应时间(ms)")
    private BigDecimal responseTime;

    /** 面板类型(IPS/VA/TN) */
    @Excel(name = "面板类型(IPS/VA/TN)")
    private String panelType;

    /** 屏幕比例 */
    @Excel(name = "屏幕比例")
    private String aspectRatio;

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

    public void setScreenSize(BigDecimal screenSize) 
    {
        this.screenSize = screenSize;
    }

    public BigDecimal getScreenSize() 
    {
        return screenSize;
    }

    public void setResolution(Long resolution) 
    {
        this.resolution = resolution;
    }

    public Long getResolution() 
    {
        return resolution;
    }

    public void setRefreshRate(Long refreshRate) 
    {
        this.refreshRate = refreshRate;
    }

    public Long getRefreshRate() 
    {
        return refreshRate;
    }

    public void setResponseTime(BigDecimal responseTime) 
    {
        this.responseTime = responseTime;
    }

    public BigDecimal getResponseTime() 
    {
        return responseTime;
    }

    public void setPanelType(String panelType) 
    {
        this.panelType = panelType;
    }

    public String getPanelType() 
    {
        return panelType;
    }

    public void setAspectRatio(String aspectRatio) 
    {
        this.aspectRatio = aspectRatio;
    }

    public String getAspectRatio() 
    {
        return aspectRatio;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("name", getName())
            .append("price", getPrice())
            .append("screenSize", getScreenSize())
            .append("resolution", getResolution())
            .append("refreshRate", getRefreshRate())
            .append("responseTime", getResponseTime())
            .append("panelType", getPanelType())
            .append("aspectRatio", getAspectRatio())
            .toString();
    }
}
