package com.spider.demo.task.service.impl;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.RequestConfig;
import com.spider.demo.mybatis.entity.Task;
import com.spider.demo.mybatis.entity.TaskModel;
import com.spider.demo.parse.dto.ResolveRuleDTO;
import com.spider.demo.parse.service.SpiderResolveRuleService;
import com.spider.demo.parse.service.SpiderResolveService;
import com.spider.demo.request.dto.RequestConfigDTO;
import com.spider.demo.request.service.SpiderHttpService;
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

    final
    SpiderRequestConfigService requestConfigService;

    final
    SpiderResolveRuleService resolveRuleService;

    public SpiderTaskDirectRunServiceImpl(SpiderTaskModelService taskModelService, SpiderTaskService taskService, SpiderRequestConfigService requestConfigService, SpiderResolveRuleService resolveRuleService, SpiderHttpService spiderHttpService, SpiderResolveService spiderResolveService) {
        this.taskModelService = taskModelService;
        this.taskService = taskService;
        this.requestConfigService = requestConfigService;
        this.resolveRuleService = resolveRuleService;
        this.spiderHttpService = spiderHttpService;
        this.spiderResolveService = spiderResolveService;
    }

    final
    SpiderHttpService spiderHttpService;

    final
    SpiderResolveService spiderResolveService;


    /**
     * 任务状态 -2人工停止 -1失败 0未开始  1进行中 2完成
     */
    private String requestConfig;
    private String resolveRule;
    private String requestValue;
    private String resolveValue;
    private Integer startTime;
    private Integer endTime;


    private Task createChildTask(Task parent, String childUrl, boolean addRefer) {
        Task child = new Task();

        child.setParentId(parent.getId());
        // 判断是否加入refer引用
        if (addRefer) {
            child.setParentUrl(parent.getUrl());
        }
        child.setDepth(parent.getDepth() + 1);
        child.setDomainName(parent.getDomainName());
        child.setInstanceId(parent.getInstanceId());
        child.setStatus(0);
        child.setTaskModelId(parent.getTaskModelId());
        child.setUrl(childUrl);

        return child;
    }

    /**
     * 任务执行核心逻辑
     *
     * @param task 任务
     */
    private void taskRun(Task task, TaskModel taskModel) {

        try {
            // 请求配置
            RequestConfigDTO requestConfig = requestConfigService.getContextByUrl(task.getUrl());
            // 解析配置
            List<ResolveRuleDTO> ruleDTOList = resolveRuleService.getContextByUrl(task.getUrl());
            // 配置日志存储
            task.setRequestConfig(JsonUtil.objectToString(requestConfig));
            task.setResolveRule(JsonUtil.objectToString(ruleDTOList));
            String html = spiderHttpService.request(requestConfig, task.getUrl());
            task.setRequestValue(html);
            Map<String, List<String>> parseData = new HashMap<>();
            for (ResolveRuleDTO ruleDTO : ruleDTOList) {
                List<String> values = spiderResolveService.parseHtml(ruleDTO, html);
                parseData.put(ruleDTO.getRule(), values);

                //values 进一步处理 递归

            }

            //存储值
            task.setResolveValue(JsonUtil.objectToString(parseData));

        } catch (CustomException ex) {
            Map<String, Object> msg = new HashMap<>(2);
            msg.put("msg", ex.getMessage());
            msg.put("stack", ex.getStackTrace());
            task.setErrorMsg(JsonUtil.objectToString(msg));
            taskService.update(task);
        }
    }

    /**
     * 定时任务 执行
     *
     * @param task 任务
     */
    @Async("taskExecutor")
    public void scheduleRun(Task task, TaskModel taskModel) {
        taskRun(task, taskModel);
    }

    /**
     * 及时任务 执行
     *
     * @param task 任务
     */
    @Async("directExecutor")
    public void immediateRun(Task task, TaskModel taskModel) {
        taskRun(task, taskModel);
    }


    /**
     * 异步执行任务的方法
     *
     * @param taskModel 任务模型定义
     */
    @Override
    public void scheduleTask(TaskModel taskModel) {
        Task task = parseTask(taskModel);
        scheduleRun(task, taskModel);
    }

    /**
     * 即时任务执行方法
     *
     * @param taskModel 任务模型定义
     */
    @Override
    public void immediateTask(TaskModel taskModel) {
        Task task = parseTask(taskModel);
        immediateRun(task, taskModel);
    }

    /**
     * 解析任务模型
     *
     * @param taskModel 任务模型
     * @return 任务实例
     */
    private Task parseTask(TaskModel taskModel) {
        Task task = new Task();
        task.setDepth(1);
        task.setDomainName(taskModel.getDomainName());
        task.setInstanceId(UuidUtil.getUUID());
        task.setStatus(0);
        task.setTaskModelId(taskModel.getId());
        task.setUrl(taskModel.getUrl());
        taskService.add(task);
        return task;
    }

}