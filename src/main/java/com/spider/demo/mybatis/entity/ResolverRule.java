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
@TableName("resolve_rule")
public class ResolverRule implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 域名
     */
    private String domainName;

    /**
     * 文本类型 1html 2json
     */
    private Integer contentType;

    /**
     * 1-css、2-re、3-xpath、4-json key
     */
    private Integer parseType;

    /**
     * 1-属性 2-值
     */
    private Integer valueType;

    /**
     * 属性key
     */
    private String attrKey;

    /**
     * 1是 2否 爬取值为url，直接递归子任务
     */
    private Integer urlDirectRequest;

    /**
     * 当再次请求值url时，是否将当前url加入refer
     */
    private Integer bindRequest;

    /**
     * 1是 2否 如果是文件直接下载
     */
    private Integer fileDirectDownload;

    private Integer createTime;

    private Integer modifyTime;

    /**
     * 逻辑删除标志 1删除 
     */
    @TableLogic
    private Integer del;


}
