package com.spider.demo.request.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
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
public class RequestConfigDTO implements Serializable {

    private static final long serialVersionUID = 1L;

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
    private Integer extendHeader;

    /**
     * 用户表示  1电脑 2手机 3平板
     */
    private Integer userAgent;

    /**
     * 解码类型 0不启用 1gzip解码
     */
    private Integer decodeType;

    /**
     * 创建时间
     */
    private Integer createTime;

    /**
     * 修改时间
     */
    private Integer modifyTime;

}
