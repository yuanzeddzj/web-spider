package com.spider.demo.task.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.spider.demo.exception.CustomException;
import com.spider.demo.mybatis.entity.TaskModel;
import com.spider.demo.task.dto.TaskModelDTO;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author 编程是一种艺术, code by zengshangxing
 * @since 2020-05-05
 */
public interface SpiderTaskModelService extends IService<TaskModel> {

    /**
     * 根据参数查询 TaskModelDTO
     *
     * @param taskModelDTO 查询参数
     * @return 列表
     * @throws CustomException 异常信息
     */
    IPage<TaskModel> list(TaskModelDTO taskModelDTO) throws CustomException;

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
     * @param taskModelDTO 实体数据
     * @throws CustomException 异常信息
     */
    void update(TaskModelDTO taskModelDTO) throws CustomException;

    /**
     * 添加实体
     *
     * @param taskModelDTO 实体数据
     * @return 主键
     * @throws CustomException 异常信息
     */
    Integer save(TaskModelDTO taskModelDTO) throws CustomException;
}
