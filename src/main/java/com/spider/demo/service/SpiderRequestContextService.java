package com.spider.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.spider.demo.dto.request.RequestContextDTO;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.RequestContext;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author 编程是一种艺术, code by zengshangxing
 * @since 2020-05-04
 */
public interface SpiderRequestContextService extends IService<RequestContext> {

    /**
     * 根据参数查询 RequestContext
     *
     * @param requestContextDTO 查询参数
     * @return requestContextDTO列表
     * @throws CustomException 异常信息
     */
    List<RequestContextDTO> listRequestContexts(RequestContextDTO requestContextDTO) throws CustomException;

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    void deleteRequestContext(Integer id) throws CustomException;

    /**
     * 通过dto更新 RequestContext
     *
     * @param requestContextDTO 实体数据
     * @throws CustomException 异常信息
     */
    void updateRequestContext(RequestContextDTO requestContextDTO) throws CustomException;

    /**
     * 添加实体
     *
     * @param requestContextDTO 实体数据
     * @throws CustomException 异常信息
     * @return 主键
     */
    Integer addRequestContext(RequestContextDTO requestContextDTO) throws CustomException;

    /**
     * 根据链接得到配置对象
     * @param url 请求链接
     * @return 配置对象
     * @throws CustomException 异常信息
     */
    RequestContextDTO getContextByUrl(String url) throws CustomException;

}
