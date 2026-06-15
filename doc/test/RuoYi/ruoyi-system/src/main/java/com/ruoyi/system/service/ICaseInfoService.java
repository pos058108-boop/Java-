package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.CaseInfo;

/**
 * 机箱信息：台式机机箱规格、尺寸、颜色参数Service接口
 * 
 * @author ruoyi
 * @date 2026-06-10
 */
public interface ICaseInfoService 
{
    /**
     * 查询机箱信息：台式机机箱规格、尺寸、颜色参数
     * 
     * @param name 机箱信息：台式机机箱规格、尺寸、颜色参数主键
     * @return 机箱信息：台式机机箱规格、尺寸、颜色参数
     */
    public CaseInfo selectCaseInfoByName(String name);

    /**
     * 查询机箱信息：台式机机箱规格、尺寸、颜色参数列表
     * 
     * @param caseInfo 机箱信息：台式机机箱规格、尺寸、颜色参数
     * @return 机箱信息：台式机机箱规格、尺寸、颜色参数集合
     */
    public List<CaseInfo> selectCaseInfoList(CaseInfo caseInfo);

    /**
     * 新增机箱信息：台式机机箱规格、尺寸、颜色参数
     * 
     * @param caseInfo 机箱信息：台式机机箱规格、尺寸、颜色参数
     * @return 结果
     */
    public int insertCaseInfo(CaseInfo caseInfo);

    /**
     * 修改机箱信息：台式机机箱规格、尺寸、颜色参数
     * 
     * @param caseInfo 机箱信息：台式机机箱规格、尺寸、颜色参数
     * @return 结果
     */
    public int updateCaseInfo(CaseInfo caseInfo);

    /**
     * 批量删除机箱信息：台式机机箱规格、尺寸、颜色参数
     * 
     * @param names 需要删除的机箱信息：台式机机箱规格、尺寸、颜色参数主键集合
     * @return 结果
     */
    public int deleteCaseInfoByNames(String names);

    /**
     * 删除机箱信息：台式机机箱规格、尺寸、颜色参数信息
     * 
     * @param name 机箱信息：台式机机箱规格、尺寸、颜色参数主键
     * @return 结果
     */
    public int deleteCaseInfoByName(String name);
}
