package com.spider.demo.api;

import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.exception.CustomException;
import com.spider.demo.parse.dto.ResolveRuleDTO;
import com.spider.demo.request.dto.RequestConfigDTO;
import com.spider.demo.request.service.SpiderHttpService;
import com.spider.demo.util.JsonUtil;
import com.spider.demo.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotEmpty;
import java.util.List;

/**
 * 微服务提供的接口
 *
 * @author zengsx
 */
@RestController
@RequestMapping("/spider-request")
public class ApiRequestController {

    final
    SpiderHttpService spiderHttpService;

    public ApiRequestController(SpiderHttpService spiderHttpService) {
        this.spiderHttpService = spiderHttpService;
    }

    @GetMapping("/getHtml")
    SpiderResponse getHtml(@RequestParam("url") String url) {
        String html = null;
        try {
            html = spiderHttpService.request(HttpMethod.GET, url, null, null);
        } catch (CustomException ex) {
            return ResponseUtil.failRes(ex.getMessage());
        }
        return ResponseUtil.okRes((Object) html);
    }

}
