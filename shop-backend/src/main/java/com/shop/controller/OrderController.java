package com.shop.controller;

import com.shop.common.Result;
import com.shop.dto.CartItemDTO;
import com.shop.dto.OrderDTO;
import com.shop.entity.Forder;
import com.shop.entity.Sorder;
import com.shop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/list")
    public Result<List<Forder>> list() {
        List<Forder> orders = orderService.getAllOrders();
        return Result.success(orders);
    }

    @GetMapping("/{id}")
    public Result<Forder> getById(@PathVariable Integer id) {
        Forder order = orderService.getOrderById(id);
        if (order != null) {
            return Result.success(order);
        }
        return Result.error("订单不存在");
    }

    @PostMapping("/create")
    public Result<Void> createOrder(
            @RequestBody OrderDTO orderDTO,
            @RequestParam List<Integer> productIds,
            @RequestParam List<Integer> numbers,
            HttpSession session) {
        String username = (String) session.getAttribute("frontUser");
        
        if (productIds.size() != numbers.size()) {
            return Result.error("商品数据不匹配");
        }
        
        List<CartItemDTO> cartItems = new ArrayList<>();
        for (int i = 0; i < productIds.size(); i++) {
            CartItemDTO item = new CartItemDTO();
            item.setProductId(productIds.get(i));
            item.setNumber(numbers.get(i));
            cartItems.add(item);
        }
        
        try {
            boolean success = orderService.createOrder(orderDTO, cartItems, username);
            if (success) {
                return Result.success("订单创建成功", null);
            } else {
                return Result.error("订单创建失败");
            }
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/status/{id}")
    public Result<Void> updateStatus(@PathVariable Integer id, @RequestParam Integer status) {
        boolean success = orderService.updateOrderStatus(id, status);
        if (success) {
            return Result.success("状态更新成功", null);
        } else {
            return Result.error("状态更新失败");
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        boolean success = orderService.deleteOrder(id);
        if (success) {
            return Result.success("删除成功", null);
        } else {
            return Result.error("删除失败");
        }
    }

    @GetMapping("/items/{orderId}")
    public Result<List<Sorder>> getOrderItems(@PathVariable Integer orderId) {
        List<Sorder> items = orderService.getOrderItems(orderId);
        return Result.success(items);
    }
}
