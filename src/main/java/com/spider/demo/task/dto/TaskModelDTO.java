package com.spider.demo.task.dto;

import com.spider.demo.bean.PageBean;
import java.io.Serializable;
import lombok.Data;
import lombok.ToString;

/**
 * <p>
 *
 * </p>
 *
 * @author 编程是一种艺术, code by zeng shang xing
 * @since 2020-05-07
 */
@Data
@ToString
public class TaskModelDTO extends PageBean implements Serializable {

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
     * 子任务递归深度 最深
     */
    private Integer childDepth;

}
