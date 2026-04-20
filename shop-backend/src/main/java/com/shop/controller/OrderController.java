package com.shop.controller;

import com.github.pagehelper.PageInfo;
import com.shop.common.Result;
import com.shop.entity.Order;
import com.shop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/page")
    public Result<PageInfo<Order>> page(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        return Result.success(orderService.listOrder(pageNum, pageSize));
    }

    @GetMapping("/user/{uid}")
    public Result<List<Order>> listByUserId(@PathVariable Integer uid) {
        return Result.success(orderService.listOrderByUid(uid));
    }

    @GetMapping("/{fid}")
    public Result<Order> getById(@PathVariable Integer fid) {
        return Result.success(orderService.getById(fid));
    }

    @PostMapping
    public Result<Void> add(@RequestBody Order order) {
        boolean success = orderService.add(order);
        return success ? Result.success() : Result.error("添加失败");
    }

    @PutMapping("/status")
    public Result<Void> updateStatus(@RequestParam Integer fid, @RequestParam Integer status) {
        boolean success = orderService.updateStatus(fid, status);
        return success ? Result.success() : Result.error("更新失败");
    }

    @DeleteMapping("/{fid}")
    public Result<Void> delete(@PathVariable Integer fid) {
        boolean success = orderService.delete(fid);
        return success ? Result.success() : Result.error("删除失败");
    }
}
