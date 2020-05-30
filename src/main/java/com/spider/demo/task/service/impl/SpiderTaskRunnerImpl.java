package com.spider.demo.task.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.Task;
import com.spider.demo.mybatis.entity.TaskModel;
import com.spider.demo.parse.dto.ResolveRuleDTO;
import com.spider.demo.parse.service.SpiderResolveRuleService;
import com.spider.demo.parse.service.SpiderResolveService;
import com.spider.demo.request.dto.RequestConfigDTO;
import com.spider.demo.request.service.SpiderHttpService;
import com.spider.demo.request.service.SpiderRequestConfigService;
import com.spider.demo.task.service.SpiderTaskModelService;
import com.spider.demo.task.service.SpiderTaskRunner;
import com.spider.demo.task.service.SpiderTaskService;
import com.spider.demo.util.HtmlUrlUtil;
import com.spider.demo.util.JsonUtil;
import com.spider.demo.util.TimeStampUtil;
import com.spider.demo.util.UuidUtil;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpMethod;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

/**
 * <pre>
 * classname SpiderTaskRunner
 * description
 * </pre>
 *
 * @author zengshangxing
 * @date 2020/5/6  19:27
 **/
@Service
@Slf4j
public class SpiderTaskRunnerImpl implements SpiderTaskRunner {

    final
    SpiderTaskModelService taskModelService;

    final
    SpiderTaskService taskService;

    final
    SpiderRequestConfigService requestConfigService;

    final
    SpiderResolveRuleService resolveRuleService;


    public SpiderTaskRunnerImpl(SpiderTaskModelService taskModelService, SpiderTaskService taskService,
            SpiderRequestConfigService requestConfigService, SpiderResolveRuleService resolveRuleService,
            SpiderHttpService spiderHttpService, SpiderResolveService spiderResolveService,
            SpiderTaskService spiderTaskService, SpiderTaskModelServiceImpl spiderTaskModelService) {
        this.taskModelService = taskModelService;
        this.taskService = taskService;
        this.requestConfigService = requestConfigService;
        this.resolveRuleService = resolveRuleService;
        this.spiderHttpService = spiderHttpService;
        this.spiderResolveService = spiderResolveService;
        this.spiderTaskService = spiderTaskService;
        this.spiderTaskModelService = spiderTaskModelService;
    }

    final
    SpiderHttpService spiderHttpService;

    final
    SpiderResolveService spiderResolveService;

    final
    SpiderTaskService spiderTaskService;

    final
    SpiderTaskModelServiceImpl spiderTaskModelService;

    /**
     * 定时任务执行次数
     */
    private Integer failTaskCount = 1;
    private Integer scheduleTaskCount = 1;

    /**
     * 执行完一次等待一分钟
     */
    @Override
    @Scheduled(fixedDelay = 1000 * 10 * 6 * 5 * 2)
    public void failTask() {
        log.info("失败任务扫描重试 开始执行第" + (failTaskCount) + "次   " + TimeStampUtil.date2String(new Date()));
        // 扫描任务
        List<Integer> ids = new ArrayList<>();
        ids.add(-1);
        ids.add(0);
        List<Task> taskList = spiderTaskService.list(
                new QueryWrapper<Task>().in("status", ids)
        );
        for (Task task : taskList) {
            TaskModel taskModel = spiderTaskModelService.getById(task.getTaskModelId());
            retryRun(task, taskModel);
        }
        log.info("失败任务扫描重试 结束执行第" + (failTaskCount++) + "次   " + TimeStampUtil.date2String(new Date()));
    }

    /**
     * 执行完一次等待一分钟  定时任务
     */
    @Override
    @Scheduled(fixedDelay = 1000 * 10 * 6 * 5)
    public void scheduleTask() {
        log.info("定时任务扫描执行 开始执行第" + (scheduleTaskCount) + "次   " + TimeStampUtil.date2String(new Date()));
        // 扫描任务
        List<TaskModel> taskModels = spiderTaskModelService.list(
                new QueryWrapper<TaskModel>().eq("task_type", 1)
        );
        for (TaskModel taskModel : taskModels) {
            scheduleTask(taskModel);
        }
        log.info("定时任务扫描执行 结束执行第" + (scheduleTaskCount++) + "次   " + TimeStampUtil.date2String(new Date()));
    }

    /**
     * 任务状态  -1失败 0未开始  1完成 任务执行核心逻辑
     *
     * @param task 任务
     */
    private void taskRun(Task task, TaskModel taskModel) {

        //正在进行中 1
        task.setStatus(1);
        taskService.updateById(task);

        try {
            //等待
            Thread.sleep(1000);
            task.setStartTime(TimeStampUtil.getNow());
            //出现异常会直接跳出
            // 请求配置
            RequestConfigDTO requestConfig = requestConfigService.getContextByUrl(task.getUrl());
            task.setRequestConfig(JsonUtil.objectToString(requestConfig));
            // 解析配置
            List<ResolveRuleDTO> ruleDTOList = resolveRuleService.getContextByUrl(task.getUrl());
            task.setResolveRule(JsonUtil.objectToString(ruleDTOList));
            String html = spiderHttpService
                    .request(HttpMethod.GET, task.getUrl(), null, task.getParentUrl());
            task.setRequestValue(html);
            Map<String, List<String>> parseData = new HashMap<>(ruleDTOList.size());
            for (ResolveRuleDTO ruleDTO : ruleDTOList) {
                List<String> values = spiderResolveService.parseHtml(ruleDTO, html);
                parseData.put(ruleDTO.getRule(), values);
                //如果 深度达到最大，则跳出
                if (task.getDepth() < taskModel.getChildDepth()) {
                    continue;
                }
                for (String value : values) {
                    //如果是链接递归
                    if (HtmlUrlUtil.isUrl(value)) {
                        if (ruleDTO.getUrlDirectRequest() == 1) {
                            Task taskChild = createChildTask(task, value, ruleDTO.getBindRequest() == 1);
                            //等待
                            Thread.sleep(1000);
                            // 1定时任务 2即时任务
                            if (taskModel.getTaskType() == 1) {
                                scheduleRun(taskChild, taskModel);
                            } else if (taskModel.getTaskType() == 2) {
                                immediateRun(taskChild, taskModel);
                            }
                        }
                    }
                }
            }
            //存储值
            task.setResolveValue(JsonUtil.objectToString(parseData));
            task.setEndTime(TimeStampUtil.getNow());
            //执行成功 2
            task.setStatus(2);
            taskService.update(task);

        } catch (CustomException | InterruptedException ex) {
            Map<String, Object> msg = new HashMap<>(2);
            msg.put("msg", ex.getMessage());
            msg.put("stack", ex.getStackTrace());
            task.setStatus(-1);
            task.setErrorMsg(JsonUtil.objectToString(msg));
            task.setEndTime(TimeStampUtil.getNow());
            taskService.update(task);
        }
    }

    /**
     * 重试任务 执行
     *
     * @param task 任务
     */
    @Async("retryExecutor")
    public void retryRun(Task task, TaskModel taskModel) {
        taskRun(task, taskModel);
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
        scheduleRun(parseTaskModel(taskModel), taskModel);
    }

    /**
     * 即时任务执行方法
     *
     * @param taskModel 任务模型定义
     */
    @Override
    public void immediateTask(TaskModel taskModel) {
        immediateRun(parseTaskModel(taskModel), taskModel);
    }


    /**
     * 用户重新执行任务
     *
     * @param task      任务
     * @param taskModel 任务模型
     */
    @Override
    public void userRetryTask(Task task, TaskModel taskModel) {
        if (taskModel.getTaskType() == 1) {
            scheduleRun(task, taskModel);
        } else {
            immediateRun(task, taskModel);
        }
    }

    /**
     * 解析任务模型
     *
     * @param taskModel 任务模型
     * @return 任务实例
     */
    private Task parseTaskModel(TaskModel taskModel) {
        Task task = new Task();
        task.setDepth(1);
        task.setDomainName(taskModel.getDomainName());
        task.setInstanceId(UuidUtil.getUUID());
        task.setStatus(0);
        task.setTaskModelId(taskModel.getId());
        task.setUrl(taskModel.getUrl());
        task.setErrorMsg("");
        task.setDel(0);
        taskService.add(task);
        return task;
    }

    /**
     * 创建子任务
     *
     * @param parent   父任务
     * @param childUrl 子任务链接
     * @param addRefer 是否启用refer头部
     * @return 子任务
     */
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
        child.setErrorMsg("");
        child.setDel(0);
        taskService.add(child);
        return child;
    }

}