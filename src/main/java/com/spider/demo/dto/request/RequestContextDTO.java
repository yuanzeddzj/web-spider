package com.spider.demo.dto.request;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 *
 * </p>
 *
 * @author 编程是一种艺术, code by zengshangxing
 * @since 2020-05-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("request_context")
public class RequestContextDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * url 匹配模式
     */
    private String urlPattern;


    /**
     * 域名
     */
    private String domainName;

    /**
     * 当前模式的头部
     */
    private String currentHeader;

    /**
     * 是否继承公共头部 1是
     */
    private Boolean extendBaseHeader;

    /**
     * 用户表示  1电脑 2手机 3平板
     */
    private Integer userAgent;

    /**
     * 解码类型 0不启用 1gzip解码
     */
    private Integer decodeType;

    private LocalDateTime createTime;

    private LocalDateTime modifyTime;

    private Integer del;


}
