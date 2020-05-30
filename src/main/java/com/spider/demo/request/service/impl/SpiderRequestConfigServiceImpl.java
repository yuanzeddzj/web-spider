package com.spider.demo.request.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.enums.ExceptionEnum;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.RequestConfig;
import com.spider.demo.mybatis.mapper.RequestConfigMapper;
import com.spider.demo.request.dto.RequestConfigDTO;
import com.spider.demo.request.service.SpiderRequestConfigService;
import com.spider.demo.util.TimeStampUtil;
import com.spider.demo.util.URLUtil;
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
 * @since 2020-05-04
 */
@Service
public class SpiderRequestConfigServiceImpl extends ServiceImpl<RequestConfigMapper, RequestConfig> implements
        SpiderRequestConfigService {

    private final AntPathMatcher path = new AntPathMatcher();

    @Override
    public IPage<RequestConfig> list(RequestConfigDTO queryParams) throws CustomException {
        IPage<RequestConfig> page = new Page<>(queryParams.getCurPage(), queryParams.getPageSize());
        return this.page(page, new QueryWrapper<RequestConfig>()
                .eq(!StringUtils.isEmpty(queryParams.getDomainName()), "domain_name", queryParams.getDomainName())
                .like(!StringUtils.isEmpty(queryParams.getUrlPattern()), "url_pattern",
                        "%" + queryParams.getUrlPattern() + "%")
        );

    }

    @Override
    public void delete(Integer id) throws CustomException {
        this.removeById(id);
    }


    @Override
    public Integer save(RequestConfigDTO requestContextDTO) throws CustomException {
        RequestConfig requestConfig = convert(requestContextDTO);
        if (requestConfig.getId() == null) {
            requestConfig.setDel(0);
            requestConfig.setCreateTime(TimeStampUtil.getNow());
        }
        requestConfig.setModifyTime(TimeStampUtil.getNow());
        this.saveOrUpdate(requestConfig);
        return requestConfig.getId();
    }

    private RequestConfig convert(RequestConfigDTO requestContextDTO) {
        RequestConfig requestConfig = new RequestConfig();
        BeanUtils.copyProperties(requestContextDTO, requestConfig);
        return requestConfig;
    }

    /**
     * 根据链接得到配置对象
     *
     * @param requestUrl 请求链接
     * @return 配置对象
     * @throws CustomException 异常信息
     */
    @Override
    public RequestConfigDTO getContextByUrl(String requestUrl) throws CustomException {
        // 获取host域名
        String host = URLUtil.getHost(requestUrl);

        List<RequestConfig> requestConfigs = this.list(new QueryWrapper<RequestConfig>()
                .eq("domain_name", host));
        String urlPath = requestUrl.replace("http://", "")
                .replace("https://", "")
                .replace(host, "");
        for (RequestConfig rc : requestConfigs) {

            if (path.match(rc.getUrlPattern(), urlPath)) {
                RequestConfigDTO dto = new RequestConfigDTO();
                BeanUtils.copyProperties(rc, dto);
                return dto;
            }
        }
        throw CustomException.getInstance(ExceptionEnum.REQUEST_CONTEXT_NOT_FOUND);
    }
}
