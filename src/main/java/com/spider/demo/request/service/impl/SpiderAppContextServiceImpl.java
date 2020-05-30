package com.spider.demo.request.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.enums.ExceptionEnum;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.AppContext;
import com.spider.demo.mybatis.mapper.AppContextMapper;
import com.spider.demo.request.dto.AppContextDTO;
import com.spider.demo.request.service.SpiderAppContextService;
import com.spider.demo.util.TimeStampUtil;
import com.spider.demo.util.URLUtil;
import java.util.List;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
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
public class SpiderAppContextServiceImpl extends ServiceImpl<AppContextMapper, AppContext> implements
        SpiderAppContextService {

    /**
     * 根据参数查询 AppContextDTO
     *
     * @param queryParams 查询参数
     * @return appContextDTO列表
     * @throws CustomException 异常信息
     */
    @Override
    public IPage<AppContext> list(AppContextDTO queryParams) throws CustomException {
        IPage<AppContext> page = new Page<>(queryParams.getCurPage(), queryParams.getPageSize());
        return page(page, new QueryWrapper<AppContext>()
                .like(!StringUtils.isEmpty(queryParams.getDomainName()), "domain_name"
                        , "%" + queryParams.getDomainName() + "%"));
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
     * @param appContextDTO 实体数据
     * @throws CustomException 异常信息
     */
    @Override
    public Integer save(AppContextDTO appContextDTO) throws CustomException {
        AppContext appContext = convert(appContextDTO);
        if (appContext.getId() == null) {
            appContext.setDel(0);
            appContext.setCreateTime(TimeStampUtil.getNow());
        }
        appContext.setModifyTime(TimeStampUtil.getNow());
        this.saveOrUpdate(appContext);
        return appContext.getId();
    }


    private AppContext convert(AppContextDTO appContextDTO) {
        AppContext appContext = new AppContext();
        BeanUtils.copyProperties(appContextDTO, appContext);
        return appContext;
    }

    /**
     * 根据链接得到配置网站配置对象
     *
     * @param url 请求链接
     * @return 全局配置对象
     * @throws CustomException 异常信息
     */
    @Override
    public AppContextDTO getContextByUrl(String url) throws CustomException {
        // 获取host域名
        String host = URLUtil.getHost(url);

        List<AppContext> appContexts = this.list(new QueryWrapper<AppContext>()
                .eq("domain_name", host));
        if (appContexts.isEmpty()) {
            throw CustomException.getInstance(ExceptionEnum.APP_CONTEXT_NOT_FOUND);
        }
        AppContextDTO dto = new AppContextDTO();
        BeanUtils.copyProperties(appContexts.get(0), dto);
        return dto;
    }
}
