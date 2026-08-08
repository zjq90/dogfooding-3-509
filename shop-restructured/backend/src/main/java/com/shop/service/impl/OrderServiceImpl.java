package com.shop.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.shop.entity.Cart;
import com.shop.entity.CartItem;
import com.shop.entity.Order;
import com.shop.entity.OrderItem;
import com.shop.mapper.OrderItemMapper;
import com.shop.mapper.OrderMapper;
import com.shop.mapper.ProductMapper;
import com.shop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {
    
    @Autowired
    private OrderMapper orderMapper;
    
    @Autowired
    private OrderItemMapper orderItemMapper;
    
    @Autowired
    private ProductMapper productMapper;
    
    @Override
    public int createOrder(Order order, Cart cart) {
        order.setTotalAmount(cart.getTotalAmount());
        order.setStatus(0);
        
        orderMapper.insert(order);
        
        List<OrderItem> items = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            OrderItem item = new OrderItem();
            item.setProductName(cartItem.getProductName());
            item.setPrice(cartItem.getPrice());
            item.setQuantity(cartItem.getQuantity());
            item.setOrderId(order.getOrderId());
            item.setProductId(cartItem.getProductId());
            items.add(item);
            
            int result = productMapper.reduceStock(cartItem.getProductId(), cartItem.getQuantity());
            if (result == 0) {
                throw new RuntimeException("商品库存不足: " + cartItem.getProductName());
            }
        }
        
        if (!items.isEmpty()) {
            orderItemMapper.batchInsert(items);
        }
        
        return order.getOrderId();
    }
    
    @Override
    @Transactional(readOnly = true)
    public Order getById(Integer orderId) {
        return orderMapper.selectByPrimaryKey(orderId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Order> listAll() {
        return orderMapper.selectAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public PageInfo<Order> listByPage(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Order> list = orderMapper.selectAll();
        return new PageInfo<>(list);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Order> listByUserId(Integer userId) {
        return orderMapper.selectByUserId(userId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Order> listByStatus(Integer status) {
        return orderMapper.selectByStatus(status);
    }
    
    @Override
    public int updateStatus(Integer orderId, Integer status) {
        Order order = new Order();
        order.setOrderId(orderId);
        order.setStatus(status);
        return orderMapper.updateByPrimaryKeySelective(order);
    }
    
    @Override
    public int delete(Integer orderId) {
        return orderMapper.deleteByPrimaryKey(orderId);
    }
}
