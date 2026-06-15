package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * CPU处理器：台式机CPU核心、主频、功耗参数对象 cpu1
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public class Cpu1 extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** CPU型号名称 */
    @Excel(name = "CPU型号名称")
    private String name;

    /** 价格(欧元) */
    @Excel(name = "价格(欧元)")
    private BigDecimal price;

    /** 物理核心数 */
    @Excel(name = "物理核心数")
    private Long coreCount;

    /** 基础主频(GHz) */
    @Excel(name = "基础主频(GHz)")
    private BigDecimal coreClock;

    /** 加速睿频(GHz) */
    @Excel(name = "加速睿频(GHz)")
    private BigDecimal boostClock;

    /** CPU微架构 */
    @Excel(name = "CPU微架构")
    private String microarchitecture;

    /** 设计功耗(W) */
    @Excel(name = "设计功耗(W)")
    private Long tdp;

    /** 核显型号(无则为空) */
    @Excel(name = "核显型号(无则为空)")
    private String graphics;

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

    public void setCoreCount(Long coreCount) 
    {
        this.coreCount = coreCount;
    }

    public Long getCoreCount() 
    {
        return coreCount;
    }

    public void setCoreClock(BigDecimal coreClock) 
    {
        this.coreClock = coreClock;
    }

    public BigDecimal getCoreClock() 
    {
        return coreClock;
    }

    public void setBoostClock(BigDecimal boostClock) 
    {
        this.boostClock = boostClock;
    }

    public BigDecimal getBoostClock() 
    {
        return boostClock;
    }

    public void setMicroarchitecture(String microarchitecture) 
    {
        this.microarchitecture = microarchitecture;
    }

    public String getMicroarchitecture() 
    {
        return microarchitecture;
    }

    public void setTdp(Long tdp) 
    {
        this.tdp = tdp;
    }

    public Long getTdp() 
    {
        return tdp;
    }

    public void setGraphics(String graphics) 
    {
        this.graphics = graphics;
    }

    public String getGraphics() 
    {
        return graphics;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("name", getName())
            .append("price", getPrice())
            .append("coreCount", getCoreCount())
            .append("coreClock", getCoreClock())
            .append("boostClock", getBoostClock())
            .append("microarchitecture", getMicroarchitecture())
            .append("tdp", getTdp())
            .append("graphics", getGraphics())
            .toString();
    }
}
