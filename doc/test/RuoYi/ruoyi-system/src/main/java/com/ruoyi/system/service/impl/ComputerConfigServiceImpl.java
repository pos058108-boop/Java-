package com.ruoyi.system.service.impl;

import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.system.domain.ComputerConfig;
import com.ruoyi.system.mapper.ComputerConfigMapper;
import com.ruoyi.system.service.IComputerConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

/**
 * 电脑配置单Service业务层处理
 */
@Service
public class ComputerConfigServiceImpl implements IComputerConfigService 
{
    @Autowired
    private ComputerConfigMapper computerConfigMapper;

    @Override
    public ComputerConfig selectComputerConfigById(Long configId) {
        return computerConfigMapper.selectComputerConfigById(configId);
    }

    @Override
    public List<ComputerConfig> selectComputerConfigList(ComputerConfig computerConfig) {
        return computerConfigMapper.selectComputerConfigList(computerConfig);
    }

    @Override
    public int insertComputerConfig(ComputerConfig computerConfig) {
        computerConfig.setConfigCode(IdUtils.fastUUID());
        computerConfig.setCreateTime(DateUtils.getNowDate());
        
        // 计算总价
        BigDecimal total = BigDecimal.ZERO;
        total = total.add(computerConfig.getCpuPrice() == null ? BigDecimal.ZERO : computerConfig.getCpuPrice());
        total = total.add(computerConfig.getMotherboardPrice() == null ? BigDecimal.ZERO : computerConfig.getMotherboardPrice());
        total = total.add(computerConfig.getMemoryPrice() == null ? BigDecimal.ZERO : computerConfig.getMemoryPrice());
        total = total.add(computerConfig.getHarddiskPrice() == null ? BigDecimal.ZERO : computerConfig.getHarddiskPrice());
        total = total.add(computerConfig.getGpuPrice() == null ? BigDecimal.ZERO : computerConfig.getGpuPrice());
        total = total.add(computerConfig.getMonitorPrice() == null ? BigDecimal.ZERO : computerConfig.getMonitorPrice());
        computerConfig.setTotalPrice(total);
        computerConfig.setStatus("0");
        
        return computerConfigMapper.insertComputerConfig(computerConfig);
    }

    @Override
    public int updateComputerConfig(ComputerConfig computerConfig) {
        computerConfig.setUpdateTime(DateUtils.getNowDate());
        return computerConfigMapper.updateComputerConfig(computerConfig);
    }

    @Override
    public int deleteComputerConfigByIds(String[] configIds) {
        return computerConfigMapper.deleteComputerConfigByIds(configIds);
    }

    @Override
    public int deleteComputerConfigById(Long configId) {
        return computerConfigMapper.deleteComputerConfigById(configId);
    }
}