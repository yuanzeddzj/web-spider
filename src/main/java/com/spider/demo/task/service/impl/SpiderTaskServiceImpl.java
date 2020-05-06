package com.spider.demo.task.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.AppContext;
import com.spider.demo.mybatis.entity.Task;
import com.spider.demo.mybatis.mapper.TaskMapper;
import com.spider.demo.request.dto.AppContextDTO;
import com.spider.demo.task.dto.TaskDTO;
import com.spider.demo.task.service.SpiderTaskService;
import java.util.List;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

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
     * @param taskDTO 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    @Override
    public List<TaskDTO> list(TaskDTO taskDTO) throws CustomException {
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
     * @param taskDTO 实体数据
     * @throws CustomException 异常信息
     */
    @Override
    public void update(TaskDTO taskDTO) throws CustomException {
        this.updateById(convert(taskDTO));
    }

    /**
     * 添加实体
     *
     * @param taskDTO 实体数据
     * @return 主键
     * @throws CustomException 异常信息
     */
    @Override
    public Integer add(TaskDTO taskDTO) throws CustomException {
        Task task = new Task();
        BeanUtils.copyProperties(taskDTO, task);
        this.save(task);
        return task.getId();
    }

    private Task convert(TaskDTO taskDTO) {
        Task task = new Task();
        BeanUtils.copyProperties(taskDTO, task);
        return task;
    }


}