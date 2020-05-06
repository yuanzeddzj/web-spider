package com.spider.demo.request.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.AuthValue;

import com.spider.demo.request.dto.AuthValueDTO;
import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 编程是一种艺术,code by zengshangxing
 * @since 2020-05-05
 */
public interface SpiderAuthValueService extends IService<AuthValue> {
    /**
     * 根据参数查询 AuthValueDTO
     *
     * @param authValueDTO 查询参数
     * @return authValueDTO列表
     * @throws CustomException 异常信息
     */
    List<AuthValueDTO> listAuthValues(AuthValueDTO authValueDTO) throws CustomException;

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    void deleteAuthValue(Integer id) throws CustomException;

    /**
     * 通过dto更新 AuthValueDTO
     *
     * @param authValueDTO 实体数据
     * @throws CustomException 异常信息
     */
    void updateAuthValue(AuthValueDTO authValueDTO) throws CustomException;

    /**
     * 添加实体
     *
     * @param authValueDTO 实体数据
     * @throws CustomException 异常信息
     * @return 主键
     */
    Integer addAuthValue(AuthValueDTO authValueDTO) throws CustomException;
}
