package com.spider.demo.task.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.Task;
import com.spider.demo.mybatis.mapper.TaskMapper;
import com.spider.demo.task.dto.TaskDTO;
import com.spider.demo.task.service.SpiderTaskService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * <pre>
 * classname SpiderTaskServiceImpl
 * description
 * </pre>
 *
 * @author zengshangxing
 * @date 2020/5/6  18:54
 **/
@Service
public class SpiderTaskServiceImpl extends ServiceImpl<TaskMapper, Task> implements
        SpiderTaskService {

    /**
     * 根据参数查询 taskDTO
     *
     * @param queryParams 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    @Override
    public IPage<Task> list(TaskDTO queryParams) throws CustomException {
        IPage<Task> page = new Page<>(queryParams.getCurPage(), queryParams.getPageSize());
        return page(page, new QueryWrapper<Task>()
                .like(!StringUtils.isEmpty(queryParams.getDomainName()), "domain_name"
                        , "%" + queryParams.getDomainName() + "%"));
    }

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    @Override
    public void delete(Integer id) throws CustomException {
        this.removeById(id);
    }

    /**
     * 通过dto更新
     *
     * @param task 实体数据
     * @throws CustomException 异常信息
     */
    @Override
    public void update(Task task) throws CustomException {
        this.updateById(task);
    }

    /**
     * 添加实体
     *
     * @param task 实体数据
     * @return 主键
     * @throws CustomException 异常信息
     */
    @Override
    public Integer add(Task task) throws CustomException {
        this.save(task);
        return task.getId();
    }

    private Task convert(TaskDTO taskDTO) {
        Task task = new Task();
        BeanUtils.copyProperties(taskDTO, task);
        return task;
    }


}