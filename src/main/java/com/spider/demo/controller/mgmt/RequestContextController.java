package com.spider.demo.controller.mgmt;


import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.dto.request.RequestContextDTO;
import com.spider.demo.exception.CustomException;
import com.spider.demo.util.ResponseUtil;
import com.spider.demo.service.SpiderRequestContextService;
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
@RequestMapping("/request-context")
public class RequestContextController {
    final SpiderRequestContextService requestContextService;

    @Autowired
    public RequestContextController(SpiderRequestContextService requestContextService) {
        this.requestContextService = requestContextService;
    }

    /**
     * 根据参数查询 RequestContext
     *
     * @param requestContextDTO 查询参数
     * @return requestContextDTO列表
     * @throws CustomException 异常信息
     */
    @GetMapping("/listRequestContexts")
    List<RequestContextDTO> listRequestContexts(@RequestBody RequestContextDTO requestContextDTO) throws CustomException {
        return requestContextService.listRequestContexts(requestContextDTO);
    }

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    @DeleteMapping("/deleteRequestContext/{id}")
    void deleteRequestContext(@PathVariable Integer id) throws CustomException {
        requestContextService.deleteRequestContext(id);
    }

    /**
     * 通过dto更新 RequestContext
     *
     * @param requestContextDTO 实体数据
     * @throws CustomException 异常信息
     */
    @PatchMapping("/updateRequestContext")
    void updateRequestContext(@RequestBody RequestContextDTO requestContextDTO) throws CustomException {
        requestContextService.updateRequestContext(requestContextDTO);
    }

    /**
     * 添加实体
     *
     * @param requestContextDTO 实体数据
     * @throws CustomException 异常信息
     */
    @PostMapping("/addRequestContext")
    SpiderResponse addRequestContext(@RequestBody RequestContextDTO requestContextDTO) throws CustomException {
        Integer primaryKey = requestContextService.addRequestContext(requestContextDTO);
        return ResponseUtil.okRes(primaryKey);
    }
}
