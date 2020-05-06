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
     * 链接
     */
    private String url;

    /**
     * 域名
     */
    private String domainName;

    /**
     * 任务状态 --  执行次数
     */
    private Integer executeTimes;

    /**
     * 是否开启
     */
    private Integer enable;

    /**
     * 任务类型 1定时任务 2立即任务
     */
    private Integer taskType;

    /**
     * 定时任务 调度值
     */
    private String scheduleValue;

    private Integer createTime;

    /**
     * 任务完成时间
     */
    private Integer modifyTime;

    @TableLogic
    private Integer del;


}
