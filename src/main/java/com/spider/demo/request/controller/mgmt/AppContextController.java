package com.spider.demo.request.controller.mgmt;


import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.exception.CustomException;
import com.spider.demo.request.dto.AppContextDTO;
import com.spider.demo.request.service.SpiderAppContextService;
import com.spider.demo.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author 编程是一种艺术, code by zengshangxing
 * @since 2020-05-04
 */
@RestController
@RequestMapping("/v1/api/app-context")
public class AppContextController {

    final
    SpiderAppContextService appContextService;

    public AppContextController(SpiderAppContextService appContextService) {
        this.appContextService = appContextService;
    }


    /**
     * 根据参数查询 AppContextDTO
     *
     * @param appContextDTO 查询参数
     * @return appContextDTO列表
     * @throws CustomException 异常信息
     */
    @GetMapping("/list")
    SpiderResponse list(@RequestBody AppContextDTO appContextDTO) throws CustomException {
        return ResponseUtil.okRes(appContextService.list(appContextDTO));
    }

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    @GetMapping("/delete/{id}")
    void delete(@PathVariable("id") Integer id) throws CustomException {

        appContextService.delete(id);
    }

    /**
     * 通过dto更新 AppContextDTO
     *
     * @param appContextDTO 实体数据
     * @throws CustomException 异常信息
     */
    @PostMapping("/update")
    void update(@RequestBody AppContextDTO appContextDTO) throws CustomException {
        appContextService.update(appContextDTO);
    }

    /**
     * 添加实体
     *
     * @param appContextDTO 实体数据
     * @return 主键
     * @throws CustomException 异常信息
     */
    @PostMapping("/add")
    SpiderResponse add(@RequestBody AppContextDTO appContextDTO) throws CustomException {
        return ResponseUtil.okRes(appContextService.add(appContextDTO));
    }


}
