package com.spider.demo.parse.service;

import com.spider.demo.parse.dto.ResolveRuleDTO;

import java.util.List;

/**
 * @author zengsx
 */
public interface SpiderResolveService {
    List<String> parseHtml(ResolveRuleDTO resolveRuleDTO,String html);
}
