package com.spider.demo.task.dto;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author 编程是一种艺术,code by zeng shang xing
 * @since 2020-05-06
 */
@Data
@ToString
public class TaskModelDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    /**
     * 链接
     */
    private String url;

    /**
     * 域名
     */
    private String domainName;

    /**
     * 累计执行次数
     */
    private Integer executeTimes;

    /**
     * 是否开启
     */
    private Integer enable;

    /**
     * 任务类型 1定时任务 2立即任务 3子任务
     */
    private Integer taskType;

    /**
     * 定时任务 调度值
     */
    private String scheduleValue;

    /**
     * 子任务递归深度 最深
     */
    private Integer childDepth;

    /**
     * 创建时间
     */
    private Integer createTime;

    /**
     * 修改时间
     */
    private Integer modifyTime;
}
