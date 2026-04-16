package com.shop.mapper;

import com.shop.entity.Order;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OrderMapper {
    
    int deleteByPrimaryKey(Integer orderId);
    
    int insert(Order record);
    
    int insertSelective(Order record);
    
    Order selectByPrimaryKey(Integer orderId);
    
    int updateByPrimaryKeySelective(Order record);
    
    int updateByPrimaryKey(Order record);
    
    List<Order> selectAll();
    
    List<Order> selectByUserId(@Param("userId") Integer userId);
    
    List<Order> selectByStatus(@Param("status") Integer status);
}
