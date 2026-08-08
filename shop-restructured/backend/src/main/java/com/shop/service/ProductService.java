package com.shop.service;

import com.github.pagehelper.PageInfo;
import com.shop.entity.Product;

import java.util.List;

public interface ProductService {
    
    List<Product> listAll();
    
    PageInfo<Product> listByPage(int pageNum, int pageSize);
    
    Product getById(Integer productId);
    
    int add(Product product);
    
    int update(Product product);
    
    int delete(Integer productId);
    
    List<Product> searchByName(String productName);
    
    List<Product> listNewProducts(Integer limit);
    
    List<Product> listHotProducts(Integer limit);
    
    boolean reduceStock(Integer productId, Integer quantity);
}
