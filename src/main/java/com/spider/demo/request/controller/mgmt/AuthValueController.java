package com.spider.demo.request.controller.mgmt;


import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.exception.CustomException;
import com.spider.demo.request.dto.AuthValueDTO;
import com.spider.demo.request.service.SpiderAuthValueService;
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
@RequestMapping("/v1/api/auth-value")
public class AuthValueController {
    final
    SpiderAuthValueService authValueService;

    public AuthValueController(SpiderAuthValueService authValueService) {
        this.authValueService = authValueService;
    }

    /**
     * 根据参数查询 AuthValueDTO
     *
     * @param authValueDTO 查询参数
     * @return authValueDTO列表
     * @throws CustomException 异常信息
     */
    @GetMapping("/list")
    SpiderResponse list(@RequestBody AuthValueDTO authValueDTO) throws CustomException {
        return ResponseUtil.okRes(authValueService.list(authValueDTO));
    }

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    @GetMapping("/delete/{id}")
    void delete(@PathVariable("id") Integer id) throws CustomException {
        authValueService.delete(id);
    }

    /**
     * 通过dto更新 AuthValueDTO
     *
     * @param authValueDTO 实体数据
     * @throws CustomException 异常信息
     */
    @PostMapping("/update")
    void update(@RequestBody AuthValueDTO authValueDTO) throws CustomException {
        authValueService.update(authValueDTO);
    }

    /**
     * 添加实体
     *
     * @param authValueDTO 实体数据
     * @return 主键
     * @throws CustomException 异常信息
     */
    @PostMapping("/add")
    SpiderResponse add(@RequestBody AuthValueDTO authValueDTO) throws CustomException {
        return ResponseUtil.okRes(authValueDTO);
    }
}
