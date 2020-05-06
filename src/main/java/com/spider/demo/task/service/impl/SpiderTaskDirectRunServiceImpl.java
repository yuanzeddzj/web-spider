package com.spider.demo.task.service.impl;

import com.spider.demo.mybatis.entity.TaskModel;
import com.spider.demo.parse.service.SpiderResolveRuleService;
import com.spider.demo.request.service.SpiderRequestConfigService;
import com.spider.demo.task.service.SpiderTaskDirectRunService;
import com.spider.demo.task.service.SpiderTaskModelService;
import com.spider.demo.task.service.SpiderTaskService;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * <pre>
 * classname SpiderTaskDirectRunServiceImpl
 * description
 * </pre>
 *
 * @author zengshangxing
 * @date 2020/5/6  19:27
 **/
public class SpiderTaskDirectRunServiceImpl implements SpiderTaskDirectRunService {

    @Autowired
    SpiderTaskModelService taskModelService;

    @Autowired
    SpiderRequestConfigService requestConfigService;

    @Autowired
    SpiderResolveRuleService resolveRuleService;

    @Autowired
    SpiderTaskService taskService;

    /**
     * 直接执行任务的方法
     *
     * @param taskModel 任务模型定义
     */
    @Override
    public void runTask(TaskModel taskModel) {

    }
}