package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.VideoCardMapper;
import com.ruoyi.system.domain.VideoCard;
import com.ruoyi.system.service.IVideoCardService;
import com.ruoyi.common.core.text.Convert;

/**
 * 独立显卡：显存、芯片组、长度、频率参数Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Service
public class VideoCardServiceImpl implements IVideoCardService 
{
    @Autowired
    private VideoCardMapper videoCardMapper;

    /**
     * 查询独立显卡：显存、芯片组、长度、频率参数
     * 
     * @param name 独立显卡：显存、芯片组、长度、频率参数主键
     * @return 独立显卡：显存、芯片组、长度、频率参数
     */
    @Override
    public VideoCard selectVideoCardByName(String name)
    {
        return videoCardMapper.selectVideoCardByName(name);
    }

    /**
     * 查询独立显卡：显存、芯片组、长度、频率参数列表
     * 
     * @param videoCard 独立显卡：显存、芯片组、长度、频率参数
     * @return 独立显卡：显存、芯片组、长度、频率参数
     */
    @Override
    public List<VideoCard> selectVideoCardList(VideoCard videoCard)
    {
        return videoCardMapper.selectVideoCardList(videoCard);
    }

    /**
     * 新增独立显卡：显存、芯片组、长度、频率参数
     * 
     * @param videoCard 独立显卡：显存、芯片组、长度、频率参数
     * @return 结果
     */
    @Override
    public int insertVideoCard(VideoCard videoCard)
    {
        return videoCardMapper.insertVideoCard(videoCard);
    }

    /**
     * 修改独立显卡：显存、芯片组、长度、频率参数
     * 
     * @param videoCard 独立显卡：显存、芯片组、长度、频率参数
     * @return 结果
     */
    @Override
    public int updateVideoCard(VideoCard videoCard)
    {
        return videoCardMapper.updateVideoCard(videoCard);
    }

    /**
     * 批量删除独立显卡：显存、芯片组、长度、频率参数
     * 
     * @param names 需要删除的独立显卡：显存、芯片组、长度、频率参数主键
     * @return 结果
     */
    @Override
    public int deleteVideoCardByNames(String names)
    {
        return videoCardMapper.deleteVideoCardByNames(Convert.toStrArray(names));
    }

    /**
     * 删除独立显卡：显存、芯片组、长度、频率参数信息
     * 
     * @param name 独立显卡：显存、芯片组、长度、频率参数主键
     * @return 结果
     */
    @Override
    public int deleteVideoCardByName(String name)
    {
        return videoCardMapper.deleteVideoCardByName(name);
    }
}
