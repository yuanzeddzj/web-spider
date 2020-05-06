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
public class AuthValueDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    /**
     * 域名
     */
    private String domainName;

    /**
     * token值 或者 cookie值
     */
    private String value;

    /**
     * 1 cookie  2 token
     */
    private Integer authType;

    /**
     * 是否启用 1是
     */
    private Integer enable;

    private Integer createTime;

    private Integer modifyTime;

}
