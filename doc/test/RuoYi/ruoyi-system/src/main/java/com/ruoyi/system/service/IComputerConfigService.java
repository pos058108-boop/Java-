package com.ruoyi.system.service;

import com.ruoyi.system.domain.ComputerConfig;
import java.util.List;

/**
 * 电脑配置单Service接口
 * 
 * @author ruoyi
 */
public interface IComputerConfigService 
{
    /**
     * 查询电脑配置单
     * 
     * @param configId 配置单ID
     * @return 电脑配置单
     */
    public ComputerConfig selectComputerConfigById(Long configId);

    /**
     * 查询电脑配置单列表
     * 
     * @param computerConfig 电脑配置单
     * @return 电脑配置单集合
     */
    public List<ComputerConfig> selectComputerConfigList(ComputerConfig computerConfig);

    /**
     * 新增电脑配置单
     * 
     * @param computerConfig 电脑配置单
     * @return 结果
     */
    public int insertComputerConfig(ComputerConfig computerConfig);

    /**
     * 修改电脑配置单
     * 
     * @param computerConfig 电脑配置单
     * @return 结果
     */
    public int updateComputerConfig(ComputerConfig computerConfig);

    /**
     * 批量删除电脑配置单
     * 
     * @param configIds 需要删除的电脑配置单ID
     * @return 结果
     */
    public int deleteComputerConfigByIds(String[] configIds);

    /**
     * 删除电脑配置单信息
     * 
     * @param configId 配置单ID
     * @return 结果
     */
    public int deleteComputerConfigById(Long configId);
}