package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 笔记本电脑对象 laptops
 * 
 * @author ruoyi
 * @date 2026-06-05
 */
public class Laptops extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 笔记本品牌 */
    @Excel(name = "笔记本品牌")
    private String Manufacturer;

    /** 笔记本型号 */
    @Excel(name = "笔记本型号")
    private String modelName;

    /** 产品类别(游戏本/办公本) */
    @Excel(name = "产品类别(游戏本/办公本)")
    private String category;

    /** 屏幕尺寸(英寸) */
    @Excel(name = "屏幕尺寸(英寸)")
    private String screenSize;

    /** 屏幕详细参数 */
    @Excel(name = "屏幕详细参数")
    private String screen;

    /** 搭载处理器型号 */
    @Excel(name = "搭载处理器型号")
    private String cpu;

    /** 内存配置 */
    @Excel(name = "内存配置")
    private String ram;

    /** 存储配置 */
    @Excel(name = "存储配置")
    private String storage;

    /** 显卡型号 */
    @Excel(name = "显卡型号")
    private String gpu;

    /** 操作系统 */
    private String operatingSystem;

    /** 系统版本 */
    private String operatingSystemVersion;

    /** 整机重量(kg) */
    private String weight;

    /** 售价(欧元) */
    @Excel(name = "售价(欧元)")
    private BigDecimal priceEuros;

    public void setManufacturer(String Manufacturer) 
    {
        this.Manufacturer = Manufacturer;
    }

    public String getManufacturer() 
    {
        return Manufacturer;
    }

    public void setModelName(String modelName) 
    {
        this.modelName = modelName;
    }

    public String getModelName() 
    {
        return modelName;
    }

    public void setCategory(String category) 
    {
        this.category = category;
    }

    public String getCategory() 
    {
        return category;
    }

    public void setScreenSize(String screenSize) 
    {
        this.screenSize = screenSize;
    }

    public String getScreenSize() 
    {
        return screenSize;
    }

    public void setScreen(String screen) 
    {
        this.screen = screen;
    }

    public String getScreen() 
    {
        return screen;
    }

    public void setCpu(String cpu) 
    {
        this.cpu = cpu;
    }

    public String getCpu() 
    {
        return cpu;
    }

    public void setRam(String ram) 
    {
        this.ram = ram;
    }

    public String getRam() 
    {
        return ram;
    }

    public void setStorage(String storage) 
    {
        this.storage = storage;
    }

    public String getStorage() 
    {
        return storage;
    }

    public void setGpu(String gpu) 
    {
        this.gpu = gpu;
    }

    public String getGpu() 
    {
        return gpu;
    }

    public void setOperatingSystem(String operatingSystem) 
    {
        this.operatingSystem = operatingSystem;
    }

    public String getOperatingSystem() 
    {
        return operatingSystem;
    }

    public void setOperatingSystemVersion(String operatingSystemVersion) 
    {
        this.operatingSystemVersion = operatingSystemVersion;
    }

    public String getOperatingSystemVersion() 
    {
        return operatingSystemVersion;
    }

    public void setWeight(String weight) 
    {
        this.weight = weight;
    }

    public String getWeight() 
    {
        return weight;
    }

    public void setPriceEuros(BigDecimal priceEuros) 
    {
        this.priceEuros = priceEuros;
    }

    public BigDecimal getPriceEuros() 
    {
        return priceEuros;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("Manufacturer", getManufacturer())
            .append("modelName", getModelName())
            .append("category", getCategory())
            .append("screenSize", getScreenSize())
            .append("screen", getScreen())
            .append("cpu", getCpu())
            .append("ram", getRam())
            .append("storage", getStorage())
            .append("gpu", getGpu())
            .append("operatingSystem", getOperatingSystem())
            .append("operatingSystemVersion", getOperatingSystemVersion())
            .append("weight", getWeight())
            .append("priceEuros", getPriceEuros())
            .toString();
    }
}
