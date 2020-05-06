package com.spider.demo.request.controller.mgmt;


import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.exception.CustomException;
import com.spider.demo.request.dto.RequestConfigDTO;
import com.spider.demo.request.service.SpiderRequestContextService;
import com.spider.demo.util.ResponseUtil;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
     * 根据参数查询 RequestConfigDTO
     *
     * @param requestContextDTO 查询参数
     * @return requestContextDTO列表
     * @throws CustomException 异常信息
     */
    @GetMapping("/listRequestContexts")
    List<RequestConfigDTO> listRequestContexts(@RequestBody RequestConfigDTO requestContextDTO) throws CustomException {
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
     * 通过dto更新 RequestConfigDTO
     *
     * @param requestContextDTO 实体数据
     * @throws CustomException 异常信息
     */
    @PatchMapping("/updateRequestContext")
    void updateRequestContext(@RequestBody RequestConfigDTO requestContextDTO) throws CustomException {
        requestContextService.updateRequestContext(requestContextDTO);
    }

    /**
     * 添加实体
     *
     * @param requestContextDTO 实体数据
     * @throws CustomException 异常信息
     */
    @PostMapping("/addRequestContext")
    SpiderResponse addRequestContext(@RequestBody RequestConfigDTO requestContextDTO) throws CustomException {
        Integer primaryKey = requestContextService.addRequestContext(requestContextDTO);
        return ResponseUtil.okRes(primaryKey);
    }
}
