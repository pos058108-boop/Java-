package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 电脑配置单对象 computer_config
 * 
 * @author ruoyi
 * @date 2026-06-12
 */
public class ComputerConfig extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 配置单ID */
    private Long configId;

    /** 配置单编号 */
    @Excel(name = "配置单编号")
    private String configCode;

    /** 用户ID */
    @Excel(name = "用户ID")
    private Long userId;

    /** 用户名称 */
    @Excel(name = "用户名称")
    private String userName;

    /** 配置单名称 */
    @Excel(name = "配置单名称")
    private String configName;

    /** CPU ID */
    @Excel(name = "CPU ID")
    private Long cpuId;

    /** CPU名称 */
    @Excel(name = "CPU名称")
    private String cpuName;

    /** CPU价格 */
    @Excel(name = "CPU价格")
    private BigDecimal cpuPrice;

    /** 主板ID */
    @Excel(name = "主板ID")
    private Long motherboardId;

    /** 主板名称 */
    @Excel(name = "主板名称")
    private String motherboardName;

    /** 主板价格 */
    @Excel(name = "主板价格")
    private BigDecimal motherboardPrice;

    /** 内存ID */
    @Excel(name = "内存ID")
    private Long memoryId;

    /** 内存名称 */
    @Excel(name = "内存名称")
    private String memoryName;

    /** 内存价格 */
    @Excel(name = "内存价格")
    private BigDecimal memoryPrice;

    /** 硬盘ID */
    @Excel(name = "硬盘ID")
    private Long harddiskId;

    /** 硬盘名称 */
    @Excel(name = "硬盘名称")
    private String harddiskName;

    /** 硬盘价格 */
    @Excel(name = "硬盘价格")
    private BigDecimal harddiskPrice;

    /** 显卡ID */
    @Excel(name = "显卡ID")
    private Long gpuId;

    /** 显卡名称 */
    @Excel(name = "显卡名称")
    private String gpuName;

    /** 显卡价格 */
    @Excel(name = "显卡价格")
    private BigDecimal gpuPrice;

    /** 显示器ID */
    @Excel(name = "显示器ID")
    private Long monitorId;

    /** 显示器名称 */
    @Excel(name = "显示器名称")
    private String monitorName;

    /** 显示器价格 */
    @Excel(name = "显示器价格")
    private BigDecimal monitorPrice;

    /** 总价 */
    @Excel(name = "总价")
    private BigDecimal totalPrice;

    /** 状态（0正常 1删除） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=删除")
    private String status;

    public void setConfigId(Long configId) 
    {
        this.configId = configId;
    }

    public Long getConfigId() 
    {
        return configId;
    }

    public void setConfigCode(String configCode) 
    {
        this.configCode = configCode;
    }

    public String getConfigCode() 
    {
        return configCode;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setUserName(String userName) 
    {
        this.userName = userName;
    }

    public String getUserName() 
    {
        return userName;
    }

    public void setConfigName(String configName) 
    {
        this.configName = configName;
    }

    public String getConfigName() 
    {
        return configName;
    }

    public void setCpuId(Long cpuId) 
    {
        this.cpuId = cpuId;
    }

    public Long getCpuId() 
    {
        return cpuId;
    }

    public void setCpuName(String cpuName) 
    {
        this.cpuName = cpuName;
    }

    public String getCpuName() 
    {
        return cpuName;
    }

    public void setCpuPrice(BigDecimal cpuPrice) 
    {
        this.cpuPrice = cpuPrice;
    }

    public BigDecimal getCpuPrice() 
    {
        return cpuPrice;
    }

    public void setMotherboardId(Long motherboardId) 
    {
        this.motherboardId = motherboardId;
    }

    public Long getMotherboardId() 
    {
        return motherboardId;
    }

    public void setMotherboardName(String motherboardName) 
    {
        this.motherboardName = motherboardName;
    }

    public String getMotherboardName() 
    {
        return motherboardName;
    }

    public void setMotherboardPrice(BigDecimal motherboardPrice) 
    {
        this.motherboardPrice = motherboardPrice;
    }

    public BigDecimal getMotherboardPrice() 
    {
        return motherboardPrice;
    }

    public void setMemoryId(Long memoryId) 
    {
        this.memoryId = memoryId;
    }

    public Long getMemoryId() 
    {
        return memoryId;
    }

    public void setMemoryName(String memoryName) 
    {
        this.memoryName = memoryName;
    }

    public String getMemoryName() 
    {
        return memoryName;
    }

    public void setMemoryPrice(BigDecimal memoryPrice) 
    {
        this.memoryPrice = memoryPrice;
    }

    public BigDecimal getMemoryPrice() 
    {
        return memoryPrice;
    }

    public void setHarddiskId(Long harddiskId) 
    {
        this.harddiskId = harddiskId;
    }

    public Long getHarddiskId() 
    {
        return harddiskId;
    }

    public void setHarddiskName(String harddiskName) 
    {
        this.harddiskName = harddiskName;
    }

    public String getHarddiskName() 
    {
        return harddiskName;
    }

    public void setHarddiskPrice(BigDecimal harddiskPrice) 
    {
        this.harddiskPrice = harddiskPrice;
    }

    public BigDecimal getHarddiskPrice() 
    {
        return harddiskPrice;
    }

    public void setGpuId(Long gpuId) 
    {
        this.gpuId = gpuId;
    }

    public Long getGpuId() 
    {
        return gpuId;
    }

    public void setGpuName(String gpuName) 
    {
        this.gpuName = gpuName;
    }

    public String getGpuName() 
    {
        return gpuName;
    }

    public void setGpuPrice(BigDecimal gpuPrice) 
    {
        this.gpuPrice = gpuPrice;
    }

    public BigDecimal getGpuPrice() 
    {
        return gpuPrice;
    }

    public void setMonitorId(Long monitorId) 
    {
        this.monitorId = monitorId;
    }

    public Long getMonitorId() 
    {
        return monitorId;
    }

    public void setMonitorName(String monitorName) 
    {
        this.monitorName = monitorName;
    }

    public String getMonitorName() 
    {
        return monitorName;
    }

    public void setMonitorPrice(BigDecimal monitorPrice) 
    {
        this.monitorPrice = monitorPrice;
    }

    public BigDecimal getMonitorPrice() 
    {
        return monitorPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) 
    {
        this.totalPrice = totalPrice;
    }

    public BigDecimal getTotalPrice() 
    {
        return totalPrice;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getStatus() 
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("configId", getConfigId())
            .append("configCode", getConfigCode())
            .append("userId", getUserId())
            .append("userName", getUserName())
            .append("configName", getConfigName())
            .append("cpuId", getCpuId())
            .append("cpuName", getCpuName())
            .append("cpuPrice", getCpuPrice())
            .append("motherboardId", getMotherboardId())
            .append("motherboardName", getMotherboardName())
            .append("motherboardPrice", getMotherboardPrice())
            .append("memoryId", getMemoryId())
            .append("memoryName", getMemoryName())
            .append("memoryPrice", getMemoryPrice())
            .append("harddiskId", getHarddiskId())
            .append("harddiskName", getHarddiskName())
            .append("harddiskPrice", getHarddiskPrice())
            .append("gpuId", getGpuId())
            .append("gpuName", getGpuName())
            .append("gpuPrice", getGpuPrice())
            .append("monitorId", getMonitorId())
            .append("monitorName", getMonitorName())
            .append("monitorPrice", getMonitorPrice())
            .append("totalPrice", getTotalPrice())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("remark", getRemark())
            .toString();
    }
}
