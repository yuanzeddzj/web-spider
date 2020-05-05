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
@TableName("request_context")
public class RequestContext implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * url 匹配模式
     */
    @TableField("url_pattern")
    private String urlPattern;

    /**
     * 域名
     */
    @TableField("domain_name")
    private String domainName;

    /**
     * 当前模式的头部
     */
    @TableField("current_header")
    private String currentHeader;

    /**
     * 是否继承公共头部 1是
     */
    @TableField("extend_base_header")
    private Boolean extendBaseHeader;

    /**
     * 用户表示  1电脑 2手机 3平板
     */
    @TableField("user_agent")
    private Integer userAgent;

    /**
     * 解码类型 0不启用 1gzip解码
     */
    @TableField("decode_type")
    private Integer decodeType;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("modify_time")
    private LocalDateTime modifyTime;

    @TableField("del")
    @TableLogic
    private Integer del;


}
