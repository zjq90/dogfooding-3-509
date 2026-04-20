package com.shop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shop.dto.CartItemDTO;
import com.shop.dto.OrderDTO;
import com.shop.entity.Forder;
import com.shop.entity.Product;
import com.shop.entity.Sorder;
import com.shop.entity.User;
import com.shop.mapper.ForderMapper;
import com.shop.mapper.ProductMapper;
import com.shop.mapper.SorderMapper;
import com.shop.mapper.UserMapper;
import com.shop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private ForderMapper forderMapper;

    @Autowired
    private SorderMapper sorderMapper;

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<Forder> getAllOrders() {
        return forderMapper.selectAllWithDetails();
    }

    @Override
    public Forder getOrderById(Integer id) {
        return forderMapper.selectByIdWithDetails(id);
    }

    @Override
    @Transactional
    public boolean createOrder(OrderDTO orderDTO, List<CartItemDTO> cartItems, String username) {
        User user = userMapper.selectByUsername(username);
        
        Forder forder = new Forder();
        forder.setName(orderDTO.getName());
        forder.setPhone(orderDTO.getPhone());
        forder.setRemark(orderDTO.getRemark());
        forder.setPost(orderDTO.getPost());
        forder.setAddress(orderDTO.getAddress());
        forder.setDate(LocalDateTime.now());
        forder.setStatus(0);
        forder.setUid(user != null ? user.getId() : null);
        
        double total = 0;
        List<Sorder> sorderList = new ArrayList<>();
        
        for (CartItemDTO item : cartItems) {
            Product product = productMapper.selectById(item.getProductId());
            if (product == null || product.getNumber() < item.getNumber()) {
                throw new RuntimeException("商品库存不足: " + (product != null ? product.getPname() : "ID:" + item.getProductId()));
            }
            
            Sorder sorder = new Sorder();
            sorder.setName(product.getPname());
            sorder.setPrice(product.getSprice());
            sorder.setNumber(item.getNumber());
            sorder.setPid(product.getId());
            sorderList.add(sorder);
            
            total += product.getSprice() * item.getNumber();
        }
        
        forder.setTotal(total);
        forderMapper.insert(forder);
        
        for (Sorder sorder : sorderList) {
            sorder.setFid(forder.getId());
        }
        sorderMapper.batchInsert(sorderList);
        
        for (CartItemDTO item : cartItems) {
            productMapper.reduceNumber(item.getProductId(), item.getNumber());
        }
        
        return true;
    }

    @Override
    @Transactional
    public boolean updateOrderStatus(Integer id, Integer status) {
        return forderMapper.updateStatus(id, status) > 0;
    }

    @Override
    @Transactional
    public boolean deleteOrder(Integer id) {
        LambdaQueryWrapper<Sorder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Sorder::getFid, id);
        sorderMapper.delete(wrapper);
        return forderMapper.deleteById(id) > 0;
    }

    @Override
    public List<Sorder> getOrderItems(Integer orderId) {
        return sorderMapper.selectByForderId(orderId);
    }
}
