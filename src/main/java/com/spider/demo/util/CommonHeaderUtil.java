package com.spider.demo.util;//package com.yuanze.request.util;
//
//import com.yuanze.request.enums.HttpHeaderEnum;
//
//import java.util.HashMap;
//import java.util.Map;
//
///**
// * @ClassName HtmlMetaUtils
// * @Description 请求配置类 工具包
// * @Author yuanzessrs
// * @Date 2019/11/28 16:43
// * @Version 1.0
// */
//public class HtmlMetaUtils {
//
//    /**
//     * @Description 生成 HtmlMeta 默认实现类
//     * @Date 16:44 2019/11/28
//     * @Param []
//     * @return com.yuanze.api.bean.HtmlMeta
//     **/
//    public static HtmlMeta getDefaultHtmlMeta(){
//        HtmlMeta htmlMeta = new HtmlMeta();
//        htmlMeta.setGzip(false);
//        htmlMeta.setEncoding("utf-8");
//        htmlMeta.setDelay(100);
//        htmlMeta.setProxy(false);
//        htmlMeta.setUseCookiePool(false);
//        htmlMeta.setUseBrowserUserAgent(true);
//        return htmlMeta;
//    }
//
//    public static Map<String,String> getDefaultHeaders(){
//        Map<String,String> headers = new HashMap<>();
//        headers.put(HttpHeaderEnum.ACCEPT.getName(),"text/plain, */*; q=0.01");
//        headers.put(HttpHeaderEnum.ACCEPT_ENCODING.getName(),"gzip, deflate, br");
//        headers.put(HttpHeaderEnum.ACCEPT_LANGUAGE.getName(),"zh-CN,zh;q=0.9");
//        return headers;
//    }
//
//}
