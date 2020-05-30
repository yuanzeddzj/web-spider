package com.spider.demo.task.dto;

import com.spider.demo.bean.PageBean;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

/**
 * <p>
 *
 * </p>
 *
 * @author 编程是一种艺术, code by zeng shang xing
 * @since 2020-05-07
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString
public class TaskDTO extends PageBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    /**
     * 任务模型id
     */
    private Integer taskModelId;

    /**
     * 如果是子任务，则具有父任务id
     */
    private Integer parentId;

    /**
     * 链接
     */
    private String url;

    /**
     * 实例 id  uuid
     */
    private String instanceId;

    /**
     * 父链接  refer
     */
    private String parentUrl;

    /**
     * 域名
     */
    private String domainName;

    /**
     * 任务状态 -2人工停止 -1失败 0未开始  1进行中 2完成
     */
    private Integer status;

    /**
     * 当前深度
     */
    private Integer depth;

    /**
     * 消息 json
     */
    private String errorMsg;

    /**
     * 请求配置 json
     */
    private String requestConfig;

    /**
     * 解析配置 json
     */
    private String resolveRule;

    /**
     * 请求值
     */
    private String requestValue;

    /**
     * 解析值
     */
    private String resolveValue;

    /**
     * 任务开始时间
     */
    private Integer startTime;

    /**
     * 任务完成时间
     */
    private Integer endTime;

}
