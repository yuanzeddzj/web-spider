package com.spider.demo.util;

import org.springframework.util.StringUtils;

/**
 * Program Name: web-spider
 * <p>
 * Description:
 * <p>
 * Created by zengshangxing on 2019/12/7
 *
 * @author zengshangxing
 * @version 1.0
 */
public class HtmlUrlUtils {

    public static String cutGetUrlEndSplitChar(String url){
        if(!StringUtils.isEmpty(url)){
            if(url.endsWith("/")){
                url = url.substring(0,url.length()-1);
            }
        }
        return url;
    }

    public static boolean isUrl(String url){
        return true;
    }
}
