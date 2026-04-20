package com.shop.mapper;

import org.apache.ibatis.annotations.Param;
import com.shop.entity.Product;

import java.util.List;
import java.util.Set;

public interface ProductMapper {
    int deleteByPrimaryKey(Integer pid);

    int insert(Product record);

    int insertSelective(Product record);

    Product selectByPrimaryKey(Integer pid);

    int updateByPrimaryKeySelective(Product record);

    int updateByPrimaryKey(Product record);

    List<Product> listProduct();

    List<Product> findByPname(String pname);

    List<Product> listNewProducts();

    List<Product> listHotProducts();

    int batchSubtractStock(@Param("list") Set<Product> products);
}
