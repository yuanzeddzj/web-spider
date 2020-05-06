package com.spider.demo.parse.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.ResolveRule;
import com.spider.demo.mybatis.mapper.ResolveRuleMapper;
import com.spider.demo.parse.dto.ResolveRuleDTO;
import com.spider.demo.parse.service.SpiderResolveRuleService;
import java.util.List;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author 编程是一种艺术, code by zengshangxing
 * @since 2020-05-05
 */
@Service
public class SpiderResolveRuleServiceImpl extends ServiceImpl<ResolveRuleMapper, ResolveRule> implements
        SpiderResolveRuleService {

    /**
     * 根据参数查询 ResolveRuleDTO
     *
     * @param resolveRuleDTO 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    @Override
    public List<ResolveRuleDTO> list(ResolveRuleDTO resolveRuleDTO) throws CustomException {
        return null;
    }

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    @Override
    public void delete(Integer id) throws CustomException {
        this.removeById(id);
    }

    /**
     * 通过dto更新
     *
     * @param resolveRuleDTO 实体数据
     * @throws CustomException 异常信息
     */
    @Override
    public void update(ResolveRuleDTO resolveRuleDTO) throws CustomException {
        this.updateById(convert(resolveRuleDTO));
    }

    /**
     * 添加实体
     *
     * @param resolveRuleDTO 实体数据
     * @return 主键
     * @throws CustomException 异常信息
     */
    @Override
    public Integer add(ResolveRuleDTO resolveRuleDTO) throws CustomException {
        ResolveRule resolverRule = new ResolveRule();
        BeanUtils.copyProperties(resolveRuleDTO, resolverRule);
        this.save(resolverRule);
        return resolverRule.getId();
    }

    private ResolveRule convert(ResolveRuleDTO resolveRuleDTO) {
        ResolveRule resolverRule = new ResolveRule();
        BeanUtils.copyProperties(resolveRuleDTO, resolverRule);
        return resolverRule;
    }

}
