package com.shop.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shop.entity.Product;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ProductMapper extends BaseMapper<Product> {

    List<Product> selectByPname(@Param("pname") String pname);

    List<Product> selectNewProducts();

    List<Product> selectHotProducts();

    int updateNumber(@Param("id") Integer id, @Param("number") Integer number);

    int reduceNumber(@Param("id") Integer id, @Param("number") Integer number);
}
