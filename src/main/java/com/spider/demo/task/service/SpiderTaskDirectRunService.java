package com.spider.demo.task.service;

import com.spider.demo.mybatis.entity.TaskModel;

/**
 * <pre>
 * classname SpiderTaskDirectRunService
 * description 直接执行任务的方法
 * </pre>
 *
 * @author zengshangxing
 * @date 2020/5/6  19:25
 **/
public interface SpiderTaskDirectRunService {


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

}