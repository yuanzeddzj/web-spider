package com.spider.demo.parse.service.impl;

import com.spider.demo.parse.dto.ResolveRuleDTO;
import com.spider.demo.parse.service.SpiderResolveService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author zengsx
 */
@Service
public class SpiderResolveServiceImpl implements SpiderResolveService {
    @Override
    public List<String> parseHtml(ResolveRuleDTO resolveRuleDTO, String html) {
        return null;
    }
}
