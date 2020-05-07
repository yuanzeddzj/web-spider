package com.spider.demo.parse.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.ResolveRule;
import com.spider.demo.parse.dto.ResolveRuleDTO;
import com.spider.demo.request.dto.RequestConfigDTO;
import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 编程是一种艺术,code by zengshangxing
 * @since 2020-05-05
 */
public interface SpiderResolveRuleService extends IService<ResolveRule> {
    /**
     * 根据参数查询 ResolveRuleDTO
     *
     * @param resolverRuleDTO 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    List<ResolveRuleDTO> list(ResolveRuleDTO resolverRuleDTO) throws CustomException;

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    void delete(Integer id) throws CustomException;

    /**
     * 通过dto更新
     *
     * @param resolverRuleDTO 实体数据
     * @throws CustomException 异常信息
     */
    void update(ResolveRuleDTO resolverRuleDTO) throws CustomException;

    /**
     * 添加实体
     *
     * @param resolverRuleDTO 实体数据
     * @throws CustomException 异常信息
     * @return 主键
     */
    Integer add(ResolveRuleDTO resolverRuleDTO) throws CustomException;

    /**
     * 根据链接得到配置对象
     * @param url 请求链接
     * @return 配置对象
     * @throws CustomException 异常信息
     */
     List<ResolveRuleDTO> getContextByUrl(String url) throws CustomException;
}
