package com.spider.demo.task.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.mybatis.entity.TaskModel;
import com.spider.demo.mybatis.mapper.TaskModelMapper;
import com.spider.demo.task.service.SpiderTaskModelService;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 编程是一种艺术,code by zengshangxing
 * @since 2020-05-05
 */
@Service
public class SpiderTaskModelServiceImpl extends ServiceImpl<TaskModelMapper, TaskModel> implements
        SpiderTaskModelService {

}
