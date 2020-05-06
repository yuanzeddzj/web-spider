package com.spider.demo.task.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.Task;
import com.spider.demo.mybatis.entity.TaskModel;
import com.spider.demo.mybatis.mapper.TaskModelMapper;
import com.spider.demo.task.dto.TaskDTO;
import com.spider.demo.task.dto.TaskModelDTO;
import com.spider.demo.task.service.SpiderTaskModelService;
import java.util.List;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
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
     * @param taskModelDTO 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    @Override
    public List<TaskModelDTO> list(TaskModelDTO taskModelDTO) throws CustomException {
        return null;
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
    public Integer add(TaskModelDTO taskModelDTO) throws CustomException {
        TaskModel taskModel = new TaskModel();
        BeanUtils.copyProperties(taskModelDTO, taskModel);
        this.save(taskModel);
        return taskModel.getId();
    }

    private TaskModel convert(TaskModelDTO taskModelDTO) {
        TaskModel taskModel = new TaskModel();
        BeanUtils.copyProperties(taskModelDTO, taskModel);
        return taskModel;
    }

}
