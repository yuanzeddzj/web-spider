package com.spider.demo.request.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.AuthValue;
import com.spider.demo.mybatis.mapper.AuthValueMapper;
import com.spider.demo.request.dto.AuthValueDTO;
import com.spider.demo.request.service.SpiderAuthValueService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author 编程是一种艺术, code by zengshangxing
 * @since 2020-05-05
 */
@Service
public class SpiderAuthValueServiceImpl extends ServiceImpl<AuthValueMapper, AuthValue> implements SpiderAuthValueService {

    /**
     * 根据参数查询 AuthValueDTO
     *
     * @param authValueDTO 查询参数
     * @return authValueDTO列表
     * @throws CustomException 异常信息
     */
    @Override
    public List<AuthValueDTO> listAuthValues(AuthValueDTO authValueDTO) throws CustomException {
        return null;
    }

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    @Override
    public void deleteAuthValue(Integer id) throws CustomException {
        this.removeById(id);
    }

    /**
     * 通过dto更新 AuthValueDTO
     *
     * @param authValueDTO 实体数据
     * @throws CustomException 异常信息
     */
    @Override
    public void updateAuthValue(AuthValueDTO authValueDTO) throws CustomException {
        this.updateById(convert(authValueDTO));
    }

    /**
     * 添加实体
     *
     * @param authValueDTO 实体数据
     * @throws CustomException 异常信息
     */
    @Override
    public Integer addAuthValue(AuthValueDTO authValueDTO) throws CustomException {
        AuthValue authValue = convert(authValueDTO);
        this.save(authValue);
        return authValue.getId();
    }

    /**
     * dto 转换 bean
     * @param authValueDTO authValueDTO值
     * @return authValue值
     */
    private AuthValue convert(AuthValueDTO authValueDTO) {
        AuthValue authValue = new AuthValue();
        BeanUtils.copyProperties(authValueDTO, authValue);
        return authValue;
    }
}
