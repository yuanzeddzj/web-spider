package com.spider.demo.mybatis.entity;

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
 * @since 2020-05-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
public class Task implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 任务模型id
     */
    @TableField("taskModelId")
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

    /**
     * 逻辑删除 1删除
     */
    @TableLogic
    private Integer del;


}
