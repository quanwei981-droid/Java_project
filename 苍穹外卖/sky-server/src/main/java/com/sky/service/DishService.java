package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public interface    DishService {
    /**
     * 新增菜品
     */
    void saveWithFlavor(DishDTO dishDTO);

    /**
     * 分页查询菜品
     */
    PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO);

    /**
     * 批量删除菜品
     */
    void deleteBatch(List<Long> ids);

    /**
     * 根据id查询菜品
     */
    @GetMapping("/{id}")
    DishVO getByIdWithFlavor(Long id);

    /**
     * 修改菜品
     */
    void updateWithFlavor(DishDTO dishDTO);

    /**
     * 菜品起/停售
     */
    void startOrStop(Integer status, long id);

    /**
     * 根据分类id查询菜品
     */
    List<Dish> list(Long categoryId);

    /**
     * 查询菜品和口味（C端）
     */
    List<DishVO> listWithFlavor(Dish dish);
}
