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
@TableName("app_context")
public class AppContext implements Serializable {

    private static final long serialVersionUID = 1797069197101258409L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 域名
     */
    private String domainName;

    /**
     * 网站描述
     */
    private String description;

    /**
     * 是否启用 1启用
     */
    private Boolean enable;

    /**
     * 是否开启代理  0不开启  1从多个中选择一个  2启用代理池
     */
    private Integer openProxy;

    /**
     * 是否开启cookie  0不开启  1从多个中选择一个  2启用cookie池
     */
    private Integer openCookie;

    /**
     * 是否开启token  0不开启  1从多个中选择一个  2启用token池
     */
    private Integer openToken;

    /**
     * 字符编码方式
     */
    private String htmlEncoding;

    /**
     * 请求时延
     */
    private Long delayTime;

    /**
     * 重试次数
     */
    private Integer retryTimes;

    /**
     * 公共头部  json
     */
    private String commonHeader;

    /**
     * 解码类型 0不启用 1gzip解码
     */
    private Integer decodeType;

    private Integer createTime;

    private Integer modifyTime;

    @TableLogic
    private Integer del;

}
