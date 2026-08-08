package com.shop.controller;

import com.github.pagehelper.PageInfo;
import com.shop.entity.Product;
import com.shop.entity.Result;
import com.shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/product")
@CrossOrigin(origins = "*")
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    @Value("${upload.path:upload/}")
    private String uploadPath;
    
    @GetMapping("/list")
    public Result<List<Product>> list() {
        return Result.success(productService.listAll());
    }
    
    @GetMapping("/page")
    public Result<PageInfo<Product>> page(@RequestParam(defaultValue = "1") int pageNum,
                                          @RequestParam(defaultValue = "10") int pageSize) {
        return Result.success(productService.listByPage(pageNum, pageSize));
    }
    
    @GetMapping("/{id}")
    public Result<Product> getById(@PathVariable Integer id) {
        Product product = productService.getById(id);
        if (product == null) {
            return Result.error("商品不存在");
        }
        return Result.success(product);
    }
    
    @PostMapping
    public Result<Integer> add(@Valid @RequestBody Product product) {
        int result = productService.add(product);
        return Result.success(result);
    }
    
    @PutMapping("/{id}")
    public Result<Integer> update(@PathVariable Integer id, @Valid @RequestBody Product product) {
        product.setProductId(id);
        int result = productService.update(product);
        return Result.success(result);
    }
    
    @DeleteMapping("/{id}")
    public Result<Integer> delete(@PathVariable Integer id) {
        int result = productService.delete(id);
        return Result.success(result);
    }
    
    @GetMapping("/search")
    public Result<List<Product>> search(@RequestParam String keyword) {
        return Result.success(productService.searchByName(keyword));
    }
    
    @GetMapping("/new")
    public Result<List<Product>> listNew(@RequestParam(defaultValue = "10") Integer limit) {
        return Result.success(productService.listNewProducts(limit));
    }
    
    @GetMapping("/hot")
    public Result<List<Product>> listHot(@RequestParam(defaultValue = "5") Integer limit) {
        return Result.success(productService.listHotProducts(limit));
    }
    
    @PostMapping("/upload")
    public Result<String> upload(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.error("上传文件为空");
        }
        
        try {
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            String newFilename = UUID.randomUUID().toString() + extension;
            
            File dest = new File(uploadPath + newFilename);
            if (!dest.getParentFile().exists()) {
                dest.getParentFile().mkdirs();
            }
            
            file.transferTo(dest);
            return Result.success(newFilename);
        } catch (IOException e) {
            return Result.error("文件上传失败: " + e.getMessage());
        }
    }
}
