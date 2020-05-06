package com.spider.demo.mybatis.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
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
 * @since 2020-05-06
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
     * 累计执行次数
     */
    @TableField("executeTimes")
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
    @TableField("childDepth")
    private Integer childDepth;

    /**
     * 创建时间
     */
    private Integer createTime;

    /**
     * 修改时间
     */
    private Integer modifyTime;

    /**
     * 逻辑删除
     */
    @TableLogic
    private Integer del;


}
