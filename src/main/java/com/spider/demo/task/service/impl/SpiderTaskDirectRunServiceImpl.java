package com.spider.demo.task.service.impl;

import com.spider.demo.mybatis.entity.TaskModel;
import com.spider.demo.parse.service.SpiderResolveRuleService;
import com.spider.demo.request.service.SpiderRequestConfigService;
import com.spider.demo.task.service.SpiderTaskDirectRunService;
import com.spider.demo.task.service.SpiderTaskModelService;
import com.spider.demo.task.service.SpiderTaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * <pre>
 * classname SpiderTaskDirectRunServiceImpl
 * description
 * </pre>
 *
 * @author zengshangxing
 * @date 2020/5/6  19:27
 **/
@Service
public class SpiderTaskDirectRunServiceImpl implements SpiderTaskDirectRunService {

    final
    SpiderTaskModelService taskModelService;

    final
    SpiderTaskService taskService;

    public SpiderTaskDirectRunServiceImpl(SpiderTaskModelService taskModelService, SpiderTaskService taskService) {
        this.taskModelService = taskModelService;
        this.taskService = taskService;
    }

    /**
     * 异步执行任务的方法
     *
     * @param taskModel 任务模型定义
     */
    @Override
    @Async("SpiderExecutor")
    public void runTask(TaskModel taskModel) {

    }
}