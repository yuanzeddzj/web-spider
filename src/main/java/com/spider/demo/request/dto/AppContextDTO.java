package com.spider.demo.request.dto;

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
public class AppContextDTO extends PageBean implements Serializable {

    private static final long serialVersionUID = -3516803112842708538L;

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
    private Integer enable;

    /**
     * 是否开启代理  0不开启  1从多个中选择一个  2启用代理池
     */
    private String proxyValue;

    /**
     * 是否开启cookie  0不开启  1从多个中选择一个  2启用cookie池
     */
    private String cookieValue;

    /**
     * 是否开启token  0不开启  1从多个中选择一个  2启用token池
     */
    private String tokenValue;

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

    /**
     * 创建时间
     */
    private Integer createTime;

    /**
     * 修改时间
     */
    private Integer modifyTime;


}
