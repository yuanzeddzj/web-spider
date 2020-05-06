package com.spider.demo.task.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.Task;
import com.spider.demo.mybatis.entity.TaskModel;
import com.spider.demo.task.dto.TaskDTO;
import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author 编程是一种艺术,code by zengshangxing
 * @since 2020-05-05
 */
public interface SpiderTaskService extends IService<Task> {
/**
     * 根据参数查询 taskDTO
     *
     * @param taskDTO 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    List<TaskDTO> list(TaskDTO taskDTO) throws CustomException;

    /**
     * 通过主键删除
     *
     * @param id 主键
     * @throws CustomException 异常信息
     */
    void delete(Integer id) throws CustomException;

    /**
     * 通过dto更新 
     *
     * @param taskDTO 实体数据
     * @throws CustomException 异常信息
     */
    void update(TaskDTO taskDTO) throws CustomException;

    /**
     * 添加实体
     *
     * @param taskDTO 实体数据
     * @throws CustomException 异常信息
     * @return 主键
     */
    Integer add(TaskDTO taskDTO) throws CustomException;
}
