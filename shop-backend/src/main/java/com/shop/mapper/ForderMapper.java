package com.shop.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.shop.entity.Forder;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ForderMapper extends BaseMapper<Forder> {

    List<Forder> selectAllWithDetails();

    Forder selectByIdWithDetails(@Param("id") Integer id);

    int updateStatus(@Param("id") Integer id, @Param("status") Integer status);
}
