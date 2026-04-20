package com.shop.controller;

import com.github.pagehelper.PageInfo;
import com.shop.common.Result;
import com.shop.entity.Product;
import com.shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/page")
    public Result<PageInfo<Product>> page(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {
        return Result.success(productService.listProduct(pageNum, pageSize));
    }

    @GetMapping("/list")
    public Result<List<Product>> list() {
        return Result.success(productService.listProduct(1, Integer.MAX_VALUE).getList());
    }

    @GetMapping("/new")
    public Result<List<Product>> listNewProducts() {
        return Result.success(productService.listNewProducts());
    }

    @GetMapping("/hot")
    public Result<List<Product>> listHotProducts() {
        return Result.success(productService.listHotProducts());
    }

    @GetMapping("/{pid}")
    public Result<Product> getById(@PathVariable Integer pid) {
        return Result.success(productService.getById(pid));
    }

    @GetMapping("/search")
    public Result<List<Product>> search(@RequestParam String keyword) {
        return Result.success(productService.findByPname(keyword));
    }

    @PostMapping
    public Result<Void> add(@RequestBody Product product) {
        boolean success = productService.add(product);
        return success ? Result.success() : Result.error("添加失败");
    }

    @PutMapping
    public Result<Void> update(@RequestBody Product product) {
        boolean success = productService.update(product);
        return success ? Result.success() : Result.error("更新失败");
    }

    @DeleteMapping("/{pid}")
    public Result<Void> delete(@PathVariable Integer pid) {
        boolean success = productService.delete(pid);
        return success ? Result.success() : Result.error("删除失败");
    }

    @PostMapping("/upload")
    public Result<String> upload(@RequestParam("file") MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            return Result.error("文件不能为空");
        }
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String newFilename = UUID.randomUUID() + extension;
        String uploadPath = System.getProperty("user.dir") + "/src/main/resources/static/uploads/";
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        file.transferTo(new File(uploadPath + newFilename));
        return Result.success("/api/uploads/" + newFilename);
    }
}
