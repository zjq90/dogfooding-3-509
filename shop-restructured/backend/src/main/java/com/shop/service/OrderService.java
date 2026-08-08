package com.shop.service;

import com.github.pagehelper.PageInfo;
import com.shop.entity.Cart;
import com.shop.entity.Order;

import java.util.List;

public interface OrderService {
    
    int createOrder(Order order, Cart cart);
    
    Order getById(Integer orderId);
    
    List<Order> listAll();
    
    PageInfo<Order> listByPage(int pageNum, int pageSize);
    
    List<Order> listByUserId(Integer userId);
    
    List<Order> listByStatus(Integer status);
    
    int updateStatus(Integer orderId, Integer status);
    
    int delete(Integer orderId);
}
