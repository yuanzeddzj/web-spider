package com.spider.demo.parse.controller.mgmt;


import com.spider.demo.bean.SpiderResponse;
import com.spider.demo.exception.CustomException;
import com.spider.demo.parse.dto.ResolverRuleDTO;
import com.spider.demo.parse.service.SpiderParseRuleService;
import com.spider.demo.util.ResponseUtil;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author 编程是一种艺术, code by zengshangxing
 * @since 2020-05-05
 */
@RestController
@RequestMapping("/v1/api/resolve")
public class ParseRuleController {

    final
    SpiderParseRuleService parseRuleService;

    public ParseRuleController(SpiderParseRuleService parseRuleService) {
        this.parseRuleService = parseRuleService;
    }

    /**
     * 根据参数查询 ResolverRuleDTO
     *
     * @param resolverRuleDTO 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    @GetMapping("/list")
    SpiderResponse list(ResolverRuleDTO resolverRuleDTO) throws CustomException {
        return ResponseUtil.okRes(parseRuleService.list(resolverRuleDTO));
    }

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    @GetMapping("/delete/{id}")
    void delete(@PathVariable Integer id) throws CustomException {
        parseRuleService.delete(id);
    }

    /**
     * 通过dto更新
     *
     * @param resolverRuleDTO 实体数据
     * @throws CustomException 异常信息
     */
    @PostMapping("/update")
    void update(@RequestBody ResolverRuleDTO resolverRuleDTO) throws CustomException {
        parseRuleService.update(resolverRuleDTO);
    }

    /**
     * 添加实体
     *
     * @param resolverRuleDTO 实体数据
     * @return 主键
     * @throws CustomException 异常信息
     */
    @PostMapping("/add")
    SpiderResponse add(@RequestBody ResolverRuleDTO resolverRuleDTO) throws CustomException {
        return ResponseUtil.okRes(parseRuleService.add(resolverRuleDTO));
    }

}
