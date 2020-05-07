package com.spider.demo.parse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.enums.ExceptionEnum;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.RequestConfig;
import com.spider.demo.mybatis.entity.ResolveRule;
import com.spider.demo.mybatis.mapper.ResolveRuleMapper;
import com.spider.demo.parse.dto.ResolveRuleDTO;
import com.spider.demo.parse.service.SpiderResolveRuleService;
import com.spider.demo.request.dto.RequestConfigDTO;
import com.spider.demo.util.URLUtil;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.AntPathMatcher;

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

    private final AntPathMatcher path = new AntPathMatcher();

    /**
     * 根据链接得到配置对象
     *
     * @param url 请求链接
     * @return 配置对象
     * @throws CustomException 异常信息
     */
    @Override
    public List<ResolveRuleDTO> getContextByUrl(String url) throws CustomException {
        // 获取host域名
        String host = URLUtil.getHost(url);

        List<ResolveRule> requestConfigs = this.list(new QueryWrapper<ResolveRule>()
                .eq("domain_name", host));

        List<ResolveRuleDTO> ruleDTOList = new ArrayList<>();
        for (ResolveRule rc : requestConfigs) {
            if (path.match(rc.getUrlPattern(), url)) {
                ResolveRuleDTO dto = new ResolveRuleDTO();
                BeanUtils.copyProperties(rc, dto);
                ruleDTOList.add(dto);
            }
        }
        if (ruleDTOList.isEmpty()) {
            throw CustomException.getInstance(ExceptionEnum.RESOLVE_CONTEXT_NOT_FOUND);
        }
        return ruleDTOList;
    }
}
