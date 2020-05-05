package com.spider.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.dto.request.RequestContextDTO;
import com.spider.demo.enums.ExceptionEnum;
import com.spider.demo.exception.CustomException;
import com.spider.demo.util.URLUtil;
import com.spider.demo.mybatis.entity.RequestContext;
import com.spider.demo.mybatis.mapper.RequestContextMapper;
import com.spider.demo.service.SpiderRequestContextService;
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
public class SpiderRequestContextServiceImpl extends ServiceImpl<RequestContextMapper, RequestContext> implements SpiderRequestContextService {
    private final AntPathMatcher path = new AntPathMatcher();

    @Override
    public List<RequestContextDTO> listRequestContexts(RequestContextDTO requestContextDTO) throws CustomException {
        List<RequestContext> requestContextList = this.list(new QueryWrapper<RequestContext>()
                .eq(requestContextDTO.getId() != null, "id", requestContextDTO.getId()));

        return requestContextList.parallelStream().map(requestContext -> {
            RequestContextDTO dto = new RequestContextDTO();
            BeanUtils.copyProperties(requestContext, dto);
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public void deleteRequestContext(Integer id) throws CustomException {
        this.removeById(id);
    }

    @Override
    public void updateRequestContext(RequestContextDTO requestContextDTO) throws CustomException {
        this.updateById(convert(requestContextDTO));
    }

    @Override
    public Integer addRequestContext(RequestContextDTO requestContextDTO) throws CustomException {
        RequestContext requestContext = convert(requestContextDTO);
        this.save(requestContext);
        return requestContext.getId();
    }

    private RequestContext convert(RequestContextDTO requestContextDTO) {
        RequestContext requestContext = new RequestContext();
        BeanUtils.copyProperties(requestContextDTO, requestContext);
        return requestContext;
    }

    /**
     * 根据链接得到配置对象
     *
     * @param requestUrl 请求链接
     * @return 配置对象
     * @throws CustomException 异常信息
     */
    @Override
    public RequestContextDTO getContextByUrl(String requestUrl) throws CustomException {
        // 获取host域名
        String host = URLUtil.getHost(requestUrl);

        List<RequestContext> requestContexts = this.list(new QueryWrapper<RequestContext>()
                .eq("domain_name", host));

        for (RequestContext rc : requestContexts) {
            if (path.match(rc.getUrlPattern(), requestUrl)) {
                RequestContextDTO dto = new RequestContextDTO();
                BeanUtils.copyProperties(rc, dto);
                return dto;
            }
        }
        throw CustomException.getInstance(ExceptionEnum.REQUEST_CONTEXT_NOT_FOUND);
    }
}
