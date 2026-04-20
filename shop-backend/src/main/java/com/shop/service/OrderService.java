package com.shop.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.shop.entity.Order;
import com.shop.entity.OrderItem;
import com.shop.entity.Product;
import com.shop.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private ProductService productService;

    public PageInfo<Order> listOrder(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Order> list = orderMapper.listOrder();
        for (Order order : list) {
            order.setOrderItems(orderMapper.listOrderItemByFid(order.getFid()));
        }
        return new PageInfo<>(list);
    }

    public Order getById(Integer fid) {
        Order order = orderMapper.selectByPrimaryKey(fid);
        if (order != null) {
            order.setOrderItems(orderMapper.listOrderItemByFid(fid));
        }
        return order;
    }

    public List<Order> listOrderByUid(Integer uid) {
        List<Order> list = orderMapper.listOrderByUid(uid);
        for (Order order : list) {
            order.setOrderItems(orderMapper.listOrderItemByFid(order.getFid()));
        }
        return list;
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean add(Order order) {
        order.setDate(new Date());
        order.setStatus(0);
        orderMapper.insertSelective(order);
        Set<Product> products = new HashSet<>();
        for (OrderItem item : order.getOrderItems()) {
            item.setFid(order.getFid());
            orderMapper.insertOrderItem(item);
            Product product = new Product();
            product.setPid(item.getPid());
            product.setNumber(item.getNumber());
            products.add(product);
        }
        productService.batchSubtractStock(products);
        return true;
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean updateStatus(Integer fid, Integer status) {
        return orderMapper.updateStatus(fid, status) > 0;
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean delete(Integer fid) {
        return orderMapper.deleteByPrimaryKey(fid) > 0;
    }
}
