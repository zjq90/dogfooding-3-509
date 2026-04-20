package com.shop.controller;

import com.shop.common.PageResult;
import com.shop.common.Result;
import com.shop.entity.Product;
import com.shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Value("${file.upload-path}")
    private String uploadPath;

    @GetMapping("/list")
    public Result<List<Product>> list() {
        List<Product> products = productService.getAll();
        return Result.success(products);
    }

    @GetMapping("/page")
    public Result<PageResult<Product>> page(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        PageResult<Product> pageResult = productService.getPageList(pageNum, pageSize);
        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    public Result<Product> getById(@PathVariable Integer id) {
        Product product = productService.getById(id);
        if (product != null) {
            return Result.success(product);
        }
        return Result.error("商品不存在");
    }

    @GetMapping("/search")
    public Result<List<Product>> search(@RequestParam String pname) {
        List<Product> products = productService.searchByName(pname);
        return Result.success(products);
    }

    @GetMapping("/new")
    public Result<List<Product>> getNewProducts() {
        List<Product> products = productService.getNewProducts();
        return Result.success(products);
    }

    @GetMapping("/hot")
    public Result<List<Product>> getHotProducts() {
        List<Product> products = productService.getHotProducts();
        return Result.success(products);
    }

    @PostMapping("/add")
    public Result<Void> add(
            Product product,
            @RequestParam(value = "file", required = false) MultipartFile file) {
        boolean success = productService.add(product, file);
        if (success) {
            return Result.success("添加成功", null);
        } else {
            return Result.error("添加失败");
        }
    }

    @PutMapping("/update")
    public Result<Void> update(
            Product product,
            @RequestParam(value = "file", required = false) MultipartFile file) {
        boolean success = productService.update(product, file);
        if (success) {
            return Result.success("更新成功", null);
        } else {
            return Result.error("更新失败");
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        boolean success = productService.delete(id);
        if (success) {
            return Result.success("删除成功", null);
        } else {
            return Result.error("删除失败");
        }
    }
}
