package com.spider.demo.parse.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.AppContext;
import com.spider.demo.mybatis.entity.ResolverRule;
import com.spider.demo.mybatis.mapper.ParseRuleMapper;
import com.spider.demo.parse.dto.ResolverRuleDTO;
import com.spider.demo.parse.service.SpiderParseRuleService;
import com.spider.demo.request.dto.AppContextDTO;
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
public class SpiderParseRuleServiceImpl extends ServiceImpl<ParseRuleMapper, ResolverRule> implements
        SpiderParseRuleService {

    /**
     * 根据参数查询 ResolverRuleDTO
     *
     * @param resolverRuleDTO 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    @Override
    public List<ResolverRuleDTO> list(ResolverRuleDTO resolverRuleDTO) throws CustomException {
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
     * @param resolverRuleDTO 实体数据
     * @throws CustomException 异常信息
     */
    @Override
    public void update(ResolverRuleDTO resolverRuleDTO) throws CustomException {
        this.updateById(convert(resolverRuleDTO));
    }

    /**
     * 添加实体
     *
     * @param resolverRuleDTO 实体数据
     * @return 主键
     * @throws CustomException 异常信息
     */
    @Override
    public Integer add(ResolverRuleDTO resolverRuleDTO) throws CustomException {
        ResolverRule resolverRule = new ResolverRule();
        BeanUtils.copyProperties(resolverRuleDTO, resolverRule);
        this.save(resolverRule);
        return resolverRule.getId();
    }

    private ResolverRule convert(ResolverRuleDTO resolverRuleDTO) {
        ResolverRule resolverRule = new ResolverRule();
        BeanUtils.copyProperties(resolverRuleDTO, resolverRule);
        return resolverRule;
    }

}
