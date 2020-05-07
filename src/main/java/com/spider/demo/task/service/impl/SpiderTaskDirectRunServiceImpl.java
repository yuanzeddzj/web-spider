package com.spider.demo.task.service.impl;

import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.RequestConfig;
import com.spider.demo.mybatis.entity.Task;
import com.spider.demo.mybatis.entity.TaskModel;
import com.spider.demo.parse.dto.ResolveRuleDTO;
import com.spider.demo.parse.service.SpiderResolveRuleService;
import com.spider.demo.request.dto.RequestConfigDTO;
import com.spider.demo.request.service.SpiderRequestConfigService;
import com.spider.demo.task.service.SpiderTaskDirectRunService;
import com.spider.demo.task.service.SpiderTaskModelService;
import com.spider.demo.task.service.SpiderTaskService;
import com.spider.demo.util.JsonUtil;
import com.spider.demo.util.TimeStampUtil;
import com.spider.demo.util.UuidUtil;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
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

    @Autowired
    SpiderRequestConfigService requestConfigService;

    @Autowired
    SpiderResolveRuleService resolveRuleService;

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
    @Async("taskExecutor")
    public void scheduleTask(TaskModel taskModel) {
        parseTask(taskModel);
    }

    /**
     * 即时任务执行方法
     *
     * @param taskModel 任务模型定义
     */
    @Override
    @Async("directExecutor")
    public void immediateTask(TaskModel taskModel) {
        parseTask(taskModel);
    }

    /**
     * 任务模型解析
     *
     * @param taskModel 任务模型
     */
    private void parseTask(TaskModel taskModel) {
        Task task = new Task();
        task.setDepth(1);
        task.setDomainName(taskModel.getDomainName());
        task.setInstanceId(UuidUtil.getUUID());
        task.setStartTime(TimeStampUtil.getNow());
        task.setStatus(0);
        task.setTaskModelId(taskModel.getId());
        task.setUrl(taskModel.getUrl());

        try {
            RequestConfigDTO requestConfig = requestConfigService.getContextByUrl(task.getUrl());
            task.setRequestConfig(JsonUtil.objectToString(requestConfig));
            List<ResolveRuleDTO> ruleDTOList = resolveRuleService.getContextByUrl(task.getUrl());
            task.setResolveRule(JsonUtil.objectToString(ruleDTOList));
        } catch (CustomException ex) {
            Map<String, Object> msg = new HashMap<>();
            msg.put("msg", ex.getMessage());
            msg.put("stack", ex.getStackTrace());
            task.setErrorMsg(JsonUtil.objectToString(msg));
        }


    }


    /**
     * 执行任务
     *
     * @param task 任务
     */
    private void run(Task task) {

    }


}