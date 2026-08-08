package com.shop.mapper;

import com.shop.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

@Mapper
public interface ProductMapper {
    
    int deleteByPrimaryKey(Integer productId);
    
    int insert(Product record);
    
    int insertSelective(Product record);
    
    Product selectByPrimaryKey(Integer productId);
    
    int updateByPrimaryKeySelective(Product record);
    
    int updateByPrimaryKey(Product record);
    
    List<Product> selectAll();
    
    List<Product> selectByName(@Param("productName") String productName);
    
    List<Product> selectNewProducts(@Param("limit") Integer limit);
    
    List<Product> selectHotProducts(@Param("limit") Integer limit);
    
    int batchUpdateStock(@Param("productIds") Set<Integer> productIds);
    
    int reduceStock(@Param("productId") Integer productId, @Param("quantity") Integer quantity);
}
