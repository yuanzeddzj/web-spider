package com.spider.demo.parse.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.enums.ExceptionEnum;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.ResolveRule;
import com.spider.demo.mybatis.mapper.ResolveRuleMapper;
import com.spider.demo.parse.dto.ResolveRuleDTO;
import com.spider.demo.parse.service.SpiderResolveRuleService;
import com.spider.demo.util.TimeStampUtil;
import com.spider.demo.util.URLUtil;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.StringUtils;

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
     * @param queryParams 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    @Override
    public IPage<ResolveRule> list(ResolveRuleDTO queryParams) throws CustomException {
        IPage<ResolveRule> page = new Page<>(queryParams.getCurPage(), queryParams.getPageSize());
        return this.page(page, new QueryWrapper<ResolveRule>()
                .eq(!StringUtils.isEmpty(queryParams.getDomainName()), "domain_name", queryParams.getDomainName())
                .like(!StringUtils.isEmpty(queryParams.getUrlPattern()), "url_pattern",
                        "%" + queryParams.getUrlPattern() + "%")
        );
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
     * 添加实体
     *
     * @param resolveRuleDTO 实体数据
     * @return 主键
     * @throws CustomException 异常信息
     */
    @Override
    public Integer save(ResolveRuleDTO resolveRuleDTO) throws CustomException {
        ResolveRule resolverRule = new ResolveRule();
        BeanUtils.copyProperties(resolveRuleDTO, resolverRule);

        if (resolverRule.getId() == null) {
            resolverRule.setCreateTime(TimeStampUtil.getNow());
            resolverRule.setDel(0);
        }
        resolverRule.setModifyTime(TimeStampUtil.getNow());
        this.saveOrUpdate(resolverRule);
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
        String urlPath = url.replace("http://", "")
                .replace("https://", "")
                .replace(host, "");
        List<ResolveRuleDTO> ruleDTOList = new ArrayList<>();
        for (ResolveRule rc : requestConfigs) {
            if (path.match(rc.getUrlPattern(), urlPath)) {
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
