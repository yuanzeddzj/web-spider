package com.spider.demo.task.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.TaskModel;
import com.spider.demo.mybatis.mapper.TaskModelMapper;
import com.spider.demo.task.dto.TaskModelDTO;
import com.spider.demo.task.service.SpiderTaskModelService;
import com.spider.demo.util.TimeStampUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author 编程是一种艺术, code by zengshangxing
 * @since 2020-05-05
 */
@Service
public class SpiderTaskModelServiceImpl extends ServiceImpl<TaskModelMapper, TaskModel> implements
        SpiderTaskModelService {

    /**
     * 根据参数查询 TaskModelDTO
     *
     * @param queryParams 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    @Override
    public IPage<TaskModel> list(TaskModelDTO queryParams) throws CustomException {
        IPage<TaskModel> page = new Page<>(queryParams.getCurPage(), queryParams.getPageSize());
        return page(page, new QueryWrapper<TaskModel>()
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
     * @param taskModelDTO 实体数据
     * @throws CustomException 异常信息
     */
    @Override
    public void update(TaskModelDTO taskModelDTO) throws CustomException {
        this.updateById(convert(taskModelDTO));
    }

    /**
     * 添加实体
     *
     * @param taskModelDTO 实体数据
     * @return 主键
     * @throws CustomException 异常信息
     */
    @Override
    public Integer save(TaskModelDTO taskModelDTO) throws CustomException {
        TaskModel taskModel = new TaskModel();
        BeanUtils.copyProperties(taskModelDTO, taskModel);

        if (taskModel.getId() == null) {
            taskModel.setCreateTime(TimeStampUtil.getNow());
            taskModel.setExecuteTimes(0);
            taskModel.setDel(0);
        }
        taskModel.setModifyTime(TimeStampUtil.getNow());
        this.saveOrUpdate(taskModel);
        return taskModel.getId();
    }

    private TaskModel convert(TaskModelDTO taskModelDTO) {
        TaskModel taskModel = new TaskModel();
        BeanUtils.copyProperties(taskModelDTO, taskModel);
        return taskModel;
    }

}
