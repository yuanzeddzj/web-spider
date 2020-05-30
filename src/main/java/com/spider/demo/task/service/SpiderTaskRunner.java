package com.spider.demo.task.service;

import com.spider.demo.mybatis.entity.Task;
import com.spider.demo.mybatis.entity.TaskModel;

/**
 * <pre>
 * classname SpiderTaskRunner
 * description 直接执行任务的方法
 * </pre>
 *
 * @author zengshangxing
 * @date 2020/5/6  19:25
 **/
public interface SpiderTaskRunner {

    void failTask();

    void scheduleTask();

    /**
     * 定时任务执行方法
     *
     * @param taskModel 任务模型定义
     */
    void scheduleTask(TaskModel taskModel);

    /**
     * 即时任务执行方法
     *
     * @param taskModel 任务模型定义
     */
    void immediateTask(TaskModel taskModel);


    /**
     * 用户重新执行任务
     *
     * @param task      任务
     * @param taskModel 任务模型
     */
    void userRetryTask(Task task, TaskModel taskModel);

}