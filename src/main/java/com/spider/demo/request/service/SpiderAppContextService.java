package com.spider.demo.request.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.AppContext;

import com.spider.demo.request.dto.AppContextDTO;
import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author 编程是一种艺术, code by zengshangxing
 * @since 2020-05-05
 */
public interface SpiderAppContextService extends IService<AppContext> {

    /**
     * 根据参数查询 AppContextDTO
     *
     * @param appContextDTO 查询参数
     * @return appContextDTO列表
     * @throws CustomException 异常信息
     */
    List<AppContextDTO> listAppContexts(AppContextDTO appContextDTO) throws CustomException;

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    void deleteAppContext(Integer id) throws CustomException;

    /**
     * 通过dto更新 AppContextDTO
     *
     * @param appContextDTO 实体数据
     * @throws CustomException 异常信息
     */
    void updateAppContext(AppContextDTO appContextDTO) throws CustomException;

    /**
     * 添加实体
     *
     * @param appContextDTO 实体数据
     * @return 主键
     * @throws CustomException 异常信息
     */
    Integer addAppContext(AppContextDTO appContextDTO) throws CustomException;

    /**
     * 根据链接得到配置网站配置对象
     *
     * @param url 请求链接
     * @return 全局配置对象
     * @throws CustomException 异常信息
     */
    AppContextDTO getContextByUrl(String url) throws CustomException;
}
