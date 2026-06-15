package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.CaseInfoMapper;
import com.ruoyi.system.domain.CaseInfo;
import com.ruoyi.system.service.ICaseInfoService;
import com.ruoyi.common.core.text.Convert;

/**
 * 机箱信息：台式机机箱规格、尺寸、颜色参数Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
@Service
public class CaseInfoServiceImpl implements ICaseInfoService 
{
    @Autowired
    private CaseInfoMapper caseInfoMapper;

    /**
     * 查询机箱信息：台式机机箱规格、尺寸、颜色参数
     * 
     * @param name 机箱信息：台式机机箱规格、尺寸、颜色参数主键
     * @return 机箱信息：台式机机箱规格、尺寸、颜色参数
     */
    @Override
    public CaseInfo selectCaseInfoByName(String name)
    {
        return caseInfoMapper.selectCaseInfoByName(name);
    }

    /**
     * 查询机箱信息：台式机机箱规格、尺寸、颜色参数列表
     * 
     * @param caseInfo 机箱信息：台式机机箱规格、尺寸、颜色参数
     * @return 机箱信息：台式机机箱规格、尺寸、颜色参数
     */
    @Override
    public List<CaseInfo> selectCaseInfoList(CaseInfo caseInfo)
    {
        return caseInfoMapper.selectCaseInfoList(caseInfo);
    }

    /**
     * 新增机箱信息：台式机机箱规格、尺寸、颜色参数
     * 
     * @param caseInfo 机箱信息：台式机机箱规格、尺寸、颜色参数
     * @return 结果
     */
    @Override
    public int insertCaseInfo(CaseInfo caseInfo)
    {
        return caseInfoMapper.insertCaseInfo(caseInfo);
    }

    /**
     * 修改机箱信息：台式机机箱规格、尺寸、颜色参数
     * 
     * @param caseInfo 机箱信息：台式机机箱规格、尺寸、颜色参数
     * @return 结果
     */
    @Override
    public int updateCaseInfo(CaseInfo caseInfo)
    {
        return caseInfoMapper.updateCaseInfo(caseInfo);
    }

    /**
     * 批量删除机箱信息：台式机机箱规格、尺寸、颜色参数
     * 
     * @param names 需要删除的机箱信息：台式机机箱规格、尺寸、颜色参数主键
     * @return 结果
     */
    @Override
    public int deleteCaseInfoByNames(String names)
    {
        return caseInfoMapper.deleteCaseInfoByNames(Convert.toStrArray(names));
    }

    /**
     * 删除机箱信息：台式机机箱规格、尺寸、颜色参数信息
     * 
     * @param name 机箱信息：台式机机箱规格、尺寸、颜色参数主键
     * @return 结果
     */
    @Override
    public int deleteCaseInfoByName(String name)
    {
        return caseInfoMapper.deleteCaseInfoByName(name);
    }
}
