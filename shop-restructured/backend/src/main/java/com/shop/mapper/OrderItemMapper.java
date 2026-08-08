package com.shop.mapper;

import com.shop.entity.OrderItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface OrderItemMapper {
    
    int deleteByPrimaryKey(Integer itemId);
    
    int insert(OrderItem record);
    
    int insertSelective(OrderItem record);
    
    OrderItem selectByPrimaryKey(Integer itemId);
    
    int updateByPrimaryKeySelective(OrderItem record);
    
    int updateByPrimaryKey(OrderItem record);
    
    List<OrderItem> selectByOrderId(@Param("orderId") Integer orderId);
    
    int batchInsert(@Param("items") List<OrderItem> items);
}
