package com.spider.demo.util;

import java.util.UUID;

/**
 * <pre>
 * classname UuidUtil
 * description
 * </pre>
 *
 * @author zengshangxing
 * @date 2020/5/7  18:53
 **/
public class UuidUtil {

    /**
     * 获取uuid
     * @return
     */
    public static String getUUID() {
        //转化为String对象
        String uuid = UUID.randomUUID().toString();
        //打印UUID
        System.out.println(uuid);
//因为UUID本身为32位只是生成时多了“-”，所以将它们去点就可
        uuid = uuid.replace("-", "");
        System.out.println(uuid);
        return uuid;
    }
}