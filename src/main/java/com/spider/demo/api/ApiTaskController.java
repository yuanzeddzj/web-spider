package com.spider.demo.api;

import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.mybatis.entity.TaskModel;
import com.spider.demo.task.service.SpiderTaskModelService;
import com.spider.demo.task.service.SpiderTaskRunner;
import com.spider.demo.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 微服务提供的接口
 *
 * @author zengsx
 */
@RestController
@RequestMapping("/spider-task")
public class ApiTaskController {

    final
    SpiderTaskModelService taskModelService;

    final
    SpiderTaskRunner spiderTaskRunner;

    public ApiTaskController(SpiderTaskModelService taskModelService, SpiderTaskRunner spiderTaskRunner) {
        this.taskModelService = taskModelService;
        this.spiderTaskRunner = spiderTaskRunner;
    }

    /**
     * 执行任务
     *
     * @param id
     * @return
     */
    @GetMapping("/taskModel/{id}")
    SpiderResponse executeTaskModel(@PathVariable Integer id) {
        TaskModel taskModel = taskModelService.getById(id);
        if (taskModel == null) {
            return ResponseUtil.failRes("找不到对应的任务模型");
        }
        if (taskModel.getTaskType() == 1) {
            spiderTaskRunner.scheduleTask(taskModel);
        } else {
            spiderTaskRunner.immediateTask(taskModel);
        }
        return ResponseUtil.okRes("任务已开始调度");
    }

}
