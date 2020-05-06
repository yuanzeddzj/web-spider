package com.spider.demo.request.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.enums.ExceptionEnum;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.RequestConfig;
import com.spider.demo.request.dto.RequestConfigDTO;
import com.spider.demo.util.URLUtil;
import com.spider.demo.mybatis.mapper.RequestContextMapper;
import com.spider.demo.request.service.SpiderRequestContextService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.AntPathMatcher;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author 编程是一种艺术, code by zengshangxing
 * @since 2020-05-04
 */
@Service
public class SpiderRequestContextServiceImpl extends ServiceImpl<RequestContextMapper, RequestConfig> implements SpiderRequestContextService {
    private final AntPathMatcher path = new AntPathMatcher();

    @Override
    public List<RequestConfigDTO> listRequestContexts(RequestConfigDTO requestContextDTO) throws CustomException {
        List<RequestConfig> requestConfigList = this.list(new QueryWrapper<RequestConfig>()
                .eq(requestContextDTO.getId() != null, "id", requestContextDTO.getId()));

        return requestConfigList.parallelStream().map(requestConfig -> {
            RequestConfigDTO dto = new RequestConfigDTO();
            BeanUtils.copyProperties(requestConfig, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public void deleteRequestContext(Integer id) throws CustomException {
        this.removeById(id);
    }

    @Override
    public void updateRequestContext(RequestConfigDTO requestContextDTO) throws CustomException {
        this.updateById(convert(requestContextDTO));
    }

    @Override
    public Integer addRequestContext(RequestConfigDTO requestContextDTO) throws CustomException {
        RequestConfig requestConfig = convert(requestContextDTO);
        this.save(requestConfig);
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

        for (RequestConfig rc : requestConfigs) {
            if (path.match(rc.getUrlPattern(), requestUrl)) {
                RequestConfigDTO dto = new RequestConfigDTO();
                BeanUtils.copyProperties(rc, dto);
                return dto;
            }
        }
        throw CustomException.getInstance(ExceptionEnum.REQUEST_CONTEXT_NOT_FOUND);
    }
}
