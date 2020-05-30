package com.spider.demo.parse.service.impl;

import cn.wanghaomiao.xpath.exception.NoSuchAxisException;
import cn.wanghaomiao.xpath.exception.NoSuchFunctionException;
import cn.wanghaomiao.xpath.exception.XpathSyntaxErrorException;
import cn.wanghaomiao.xpath.model.JXDocument;
import com.spider.demo.parse.dto.ResolveRuleDTO;
import com.spider.demo.parse.service.SpiderResolveService;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * @author zengsx
 */
@Service
public class SpiderResolveServiceImpl implements SpiderResolveService {

    @Override
    public List<String> parseHtml(ResolveRuleDTO resolveRuleDTO, String html) {
        List<String> values = new ArrayList<>();
        if (resolveRuleDTO.getParseType() == 1) {
            // css
            Document document = Jsoup.parse(html);
            //  将字符串解析成Document对象
            Elements elements = document.select(resolveRuleDTO.getRule());
            //  选择children类的子元素a标签
            for (Element element : elements) {
                if (resolveRuleDTO.getValueType() == 1 && !StringUtils.isEmpty(resolveRuleDTO.getAttrKey())) {
                    //属性
                    String prefix = "";
                    if ("href".equals(resolveRuleDTO.getAttrKey())) {
                        prefix = "http://" + resolveRuleDTO.getDomainName();
                    }
                    values.add(prefix + element.attr(resolveRuleDTO.getAttrKey()));
                    continue;
                }
                values.add(element.text());
            }
            return values;
        }
        if (resolveRuleDTO.getParseType() == 2) {
            // re
            Pattern pattern = Pattern.compile(resolveRuleDTO.getRule());
            Matcher matcher = pattern.matcher(html);
            while (matcher.find()) {
                values.add(matcher.group());
            }
            return values;
        }
        if (resolveRuleDTO.getParseType() == 3) {
            //xpath

            JXDocument jxDocument = new JXDocument(html);
            List<Object> rs = null;
            try {
                rs = jxDocument.sel(resolveRuleDTO.getRule());
                for (Object o : rs) {
                    if (o instanceof Element) {
                        Element element = (Element) o;
                        if (resolveRuleDTO.getValueType() == 1 && !StringUtils.isEmpty(resolveRuleDTO.getAttrKey())) {
                            //属性
                            String prefix = "";
                            if ("href".equals(resolveRuleDTO.getAttrKey())) {
                                prefix = "http://" + resolveRuleDTO.getDomainName();
                            }
                            values.add(prefix + element.attr(resolveRuleDTO.getAttrKey()));
                            continue;
                        }
                        values.add(element.text());
                    }
                }
            } catch (NoSuchAxisException | NoSuchFunctionException | XpathSyntaxErrorException e) {
                e.printStackTrace();
            }

        }
        return null;
    }


}
