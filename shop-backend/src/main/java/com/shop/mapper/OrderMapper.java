package com.shop.mapper;

import com.shop.entity.Order;
import com.shop.entity.OrderItem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface OrderMapper {
    int deleteByPrimaryKey(Integer fid);

    int insert(Order record);

    int insertSelective(Order record);

    Order selectByPrimaryKey(Integer fid);

    int updateByPrimaryKeySelective(Order record);

    int updateByPrimaryKey(Order record);

    List<Order> listOrder();

    List<Order> listOrderByUid(Integer uid);

    int insertOrderItem(OrderItem orderItem);

    List<OrderItem> listOrderItemByFid(Integer fid);

    int updateStatus(@Param("fid") Integer fid, @Param("status") Integer status);
}
