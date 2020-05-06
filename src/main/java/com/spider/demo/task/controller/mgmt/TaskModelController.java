package com.spider.demo.task.controller.mgmt;


import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.exception.CustomException;
import com.spider.demo.task.dto.TaskModelDTO;
import com.spider.demo.task.service.SpiderTaskModelService;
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
 * @since 2020-05-05
 */
@RestController
@RequestMapping("/v1/api/task-model")
public class TaskModelController {

    final
    SpiderTaskModelService taskModelService;

    public TaskModelController(SpiderTaskModelService taskModelService) {
        this.taskModelService = taskModelService;
    }

    /**
     * 根据参数查询 TaskModelDTO
     *
     * @param taskModelDTO 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    @GetMapping("/list")
    SpiderResponse list(@RequestBody TaskModelDTO taskModelDTO) throws CustomException {
        return ResponseUtil.okRes(taskModelService.list(taskModelDTO));
    }

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    @GetMapping("/delete/{id}")
    void delete(@PathVariable("id") Integer id) throws CustomException {
        taskModelService.delete(id);
    }

    /**
     * 通过dto更新
     *
     * @param taskModelDTO 实体数据
     * @throws CustomException 异常信息
     */
    @PostMapping("/update")
    void update(@RequestBody TaskModelDTO taskModelDTO) throws CustomException {
        taskModelService.update(taskModelDTO);
    }

    /**
     * 添加实体
     *
     * @param taskModelDTO 实体数据
     * @return 主键
     * @throws CustomException 异常信息
     */
    @PostMapping("/add")
    SpiderResponse add(@RequestBody TaskModelDTO taskModelDTO) throws CustomException {
        return ResponseUtil.okRes(taskModelService.add(taskModelDTO));
    }
}
