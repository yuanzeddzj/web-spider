package com.spider.demo.api;

import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.parse.dto.ResolveRuleDTO;
import com.spider.demo.parse.service.SpiderResolveRuleService;
import com.spider.demo.parse.service.SpiderResolveService;
import com.spider.demo.request.dto.RequestConfigDTO;
import com.spider.demo.request.service.SpiderHttpService;
import com.spider.demo.request.service.SpiderRequestConfigService;
import com.spider.demo.util.JsonUtil;
import com.spider.demo.util.ResponseUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 微服务提供的接口
 *
 * @author zengsx
 */
@RestController
@RequestMapping("/spider-run")
public class ApiDirectController {

    @Autowired
    SpiderHttpService spiderHttpService;
    @Autowired
    SpiderResolveService spiderResolveService;
    @Autowired
    SpiderRequestConfigService requestConfigService;
    @Autowired
    SpiderResolveRuleService resolveRuleService;

    @GetMapping("/start")
    SpiderResponse getHtml(@RequestParam("url") String url) {
        Map<String, String> data = new HashMap<>(5);
        try {
            //出现异常会直接跳出
            // 请求配置
            RequestConfigDTO requestConfig = requestConfigService.getContextByUrl(url);
            // 解析配置
            List<ResolveRuleDTO> ruleDTOList = resolveRuleService.getContextByUrl(url);
            String html = spiderHttpService
                    .request(HttpMethod.GET, url, null, null);
            Map<String, List<String>> parseData = new HashMap<>(ruleDTOList.size());
            for (ResolveRuleDTO ruleDTO : ruleDTOList) {
                List<String> values = spiderResolveService.parseHtml(ruleDTO, html);
                parseData.put(ruleDTO.getRule(), values);
            }
            //存储值
            JsonUtil.objectToString(parseData);
            data.put("requestConfig", JsonUtil.objectToString(requestConfig));
            data.put("requestValue", html);
            data.put("parseConfig", JsonUtil.objectToString(ruleDTOList));
            data.put("parseValue", JsonUtil.objectToString(parseData));
        } catch (Exception e) {
            data.put("errorMsg", e.getMessage() + "\n" + JsonUtil.objectToString(e.getStackTrace()));
            return ResponseUtil.res("解析出错", data);
        }
        return ResponseUtil.res("解析成功", data);
    }

}
