package com.spider.demo.mybatis.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author 编程是一种艺术,code by zeng shang xing
 * @since 2020-05-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("task_model")
public class TaskModel implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 如果是子任务，则具有父任务id
     */
    @TableField("parent_id")
    private Integer parentId;

    /**
     * 链接
     */
    @TableField("url")
    private String url;

    /**
     * 域名
     */
    @TableField("domain_name")
    private String domainName;

    /**
     * 任务状态
     */
    @TableField("status")
    private Integer status;

    /**
     * 消息 json
     */
    @TableField("msg")
    private String msg;

    /**
     * 请求配置 json
     */
    @TableField("request_context")
    private String requestContext;

    /**
     * 解析配置 json
     */
    @TableField("parse_rule")
    private String parseRule;

    /**
     * 请求值
     */
    @TableField("request_value")
    private String requestValue;

    /**
     * 解析值
     */
    @TableField("parse_value")
    private String parseValue;

    /**
     * 是否开启
     */
    @TableField("enable")
    private Boolean enable;

    /**
     * 任务类型 1定时任务 2立即任务 3子任务
     */
    @TableField("task_type")
    private Integer taskType;

    /**
     * 定时任务 调度值
     */
    @TableField("schedule_value")
    private String scheduleValue;

    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 任务完成时间
     */
    @TableField("finish_time")
    private LocalDateTime finishTime;

    @TableField("del")
    @TableLogic
    private Integer del;


}
