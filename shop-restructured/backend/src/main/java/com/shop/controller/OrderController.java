package com.shop.controller;

import com.github.pagehelper.PageInfo;
import com.shop.entity.Cart;
import com.shop.entity.Order;
import com.shop.entity.Result;
import com.shop.entity.User;
import com.shop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/order")
@CrossOrigin(origins = "*", allowCredentials = "true")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    private static final String CART_SESSION_KEY = "cart";
    
    @PostMapping
    public Result<String> createOrder(@Valid @RequestBody Order order, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        
        Cart cart = (Cart) session.getAttribute(CART_SESSION_KEY);
        if (cart == null || cart.getItems().isEmpty()) {
            return Result.error("购物车为空");
        }
        
        order.setUserId(user.getUserId());
        
        try {
            int orderId = orderService.createOrder(order, cart);
            session.removeAttribute(CART_SESSION_KEY);
            return Result.success("订单提交成功，订单号：" + orderId);
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }
    
    @GetMapping("/{id}")
    public Result<Order> getById(@PathVariable Integer id) {
        Order order = orderService.getById(id);
        if (order == null) {
            return Result.error("订单不存在");
        }
        return Result.success(order);
    }
    
    @GetMapping("/list")
    public Result<List<Order>> list() {
        return Result.success(orderService.listAll());
    }
    
    @GetMapping("/page")
    public Result<PageInfo<Order>> page(@RequestParam(defaultValue = "1") int pageNum,
                                        @RequestParam(defaultValue = "10") int pageSize) {
        return Result.success(orderService.listByPage(pageNum, pageSize));
    }
    
    @GetMapping("/my")
    public Result<List<Order>> myOrders(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "请先登录");
        }
        return Result.success(orderService.listByUserId(user.getUserId()));
    }
    
    @PutMapping("/{id}/status")
    public Result<Integer> updateStatus(@PathVariable Integer id, @RequestParam Integer status) {
        int result = orderService.updateStatus(id, status);
        return Result.success(result);
    }
    
    @DeleteMapping("/{id}")
    public Result<Integer> delete(@PathVariable Integer id) {
        int result = orderService.delete(id);
        return Result.success(result);
    }
}
