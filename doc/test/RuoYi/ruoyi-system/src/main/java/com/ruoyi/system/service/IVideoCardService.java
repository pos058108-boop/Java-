package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.VideoCard;

/**
 * 独立显卡：显存、芯片组、长度、频率参数Service接口
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public interface IVideoCardService 
{
    /**
     * 查询独立显卡：显存、芯片组、长度、频率参数
     * 
     * @param name 独立显卡：显存、芯片组、长度、频率参数主键
     * @return 独立显卡：显存、芯片组、长度、频率参数
     */
    public VideoCard selectVideoCardByName(String name);

    /**
     * 查询独立显卡：显存、芯片组、长度、频率参数列表
     * 
     * @param videoCard 独立显卡：显存、芯片组、长度、频率参数
     * @return 独立显卡：显存、芯片组、长度、频率参数集合
     */
    public List<VideoCard> selectVideoCardList(VideoCard videoCard);

    /**
     * 新增独立显卡：显存、芯片组、长度、频率参数
     * 
     * @param videoCard 独立显卡：显存、芯片组、长度、频率参数
     * @return 结果
     */
    public int insertVideoCard(VideoCard videoCard);

    /**
     * 修改独立显卡：显存、芯片组、长度、频率参数
     * 
     * @param videoCard 独立显卡：显存、芯片组、长度、频率参数
     * @return 结果
     */
    public int updateVideoCard(VideoCard videoCard);

    /**
     * 批量删除独立显卡：显存、芯片组、长度、频率参数
     * 
     * @param names 需要删除的独立显卡：显存、芯片组、长度、频率参数主键集合
     * @return 结果
     */
    public int deleteVideoCardByNames(String names);

    /**
     * 删除独立显卡：显存、芯片组、长度、频率参数信息
     * 
     * @param name 独立显卡：显存、芯片组、长度、频率参数主键
     * @return 结果
     */
    public int deleteVideoCardByName(String name);
}
