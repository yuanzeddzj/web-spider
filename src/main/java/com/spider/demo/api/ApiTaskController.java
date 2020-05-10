package com.spider.demo.api;

import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.mybatis.entity.Task;
import com.spider.demo.mybatis.entity.TaskModel;
import com.spider.demo.task.service.SpiderTaskModelService;
import com.spider.demo.task.service.SpiderTaskRunner;
import com.spider.demo.task.service.SpiderTaskService;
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
    SpiderTaskService taskService;

    final
    SpiderTaskRunner spiderTaskRunner;

    public ApiTaskController(SpiderTaskModelService taskModelService, SpiderTaskRunner spiderTaskRunner, SpiderTaskService taskService) {
        this.taskModelService = taskModelService;
        this.spiderTaskRunner = spiderTaskRunner;
        this.taskService = taskService;
    }

    /**
     * 执行任务模型
     *
     * @param id 任务模型id
     * @return 返回信息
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


    /**
     * 执行任务
     *
     * @param id 任务id
     * @return 返回信息
     */
    @GetMapping("/task/{id}")
    SpiderResponse executeTask(@PathVariable Integer id) {
        Task task = taskService.getById(id);
        if (task == null) {
            return ResponseUtil.failRes("找不到对应的任务实例");
        }
        TaskModel taskModel = taskModelService.getById(task.getTaskModelId());
        if (taskModel == null) {
            return ResponseUtil.failRes("找不到对应的任务模型");
        }
        if (taskModel.getTaskType() == 1) {
            spiderTaskRunner.scheduleTask(taskModel);
        } else {
            spiderTaskRunner.immediateTask(taskModel);
        }
        return ResponseUtil.okRes("任务实例重新调度");
    }

}
