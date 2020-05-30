package com.spider.demo.task.controller;


import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.exception.CustomException;
import com.spider.demo.task.dto.TaskDTO;
import com.spider.demo.task.service.SpiderTaskService;
import com.spider.demo.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author 编程是一种艺术, code by zengshangxing
 * @since 2020-05-05
 */
@RestController
@RequestMapping("/v1/api/task-instance")
public class TaskInstanceController {

    final
    SpiderTaskService taskService;

    @Autowired
    public TaskInstanceController(SpiderTaskService taskService) {
        this.taskService = taskService;
    }

    /**
     * 根据参数查询 TaskModelDTO
     *
     * @param taskDTO 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    @GetMapping("/list")
    SpiderResponse list(TaskDTO taskDTO) throws CustomException {
        return ResponseUtil.okRes(taskService.list(taskDTO));
    }
}
