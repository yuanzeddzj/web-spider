package com.spider.demo.mybatis.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 *
 * </p>
 *
 * @author 编程是一种艺术, code by zeng shang xing
 * @since 2020-05-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("task")
public class Task implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 任务模型id
     */
    private Integer taskModelId;


    /**
     * 父任务id
     */
    private Integer parentId;

    /**
     * 链接
     */
    private String url;

    /**
     * 父链接  refer
     */
    private String parentUrl;

    /**
     * 域名
     */
    private String domainName;

    /**
     * 任务状态 -2人工停止 -1失败 0未开始  1完成
     */
    private Integer status;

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


    private Integer startTime;

    /**
     * 任务完成时间
     */
    private Integer endTime;

    @TableLogic
    private Integer del;


}
