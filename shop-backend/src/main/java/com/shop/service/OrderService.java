package com.shop.service;

import com.shop.dto.CartItemDTO;
import com.shop.dto.OrderDTO;
import com.shop.entity.Forder;
import com.shop.entity.Sorder;

import java.util.List;

public interface OrderService {

    List<Forder> getAllOrders();

    Forder getOrderById(Integer id);

    boolean createOrder(OrderDTO orderDTO, List<CartItemDTO> cartItems, String username);

    boolean updateOrderStatus(Integer id, Integer status);

    boolean deleteOrder(Integer id);

    List<Sorder> getOrderItems(Integer orderId);
}
