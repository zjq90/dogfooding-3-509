package com.shop.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shop.common.PageResult;
import com.shop.entity.Product;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ProductService {

    PageResult<Product> getPageList(int pageNum, int pageSize);

    List<Product> getAll();

    Product getById(Integer id);

    List<Product> searchByName(String pname);

    List<Product> getNewProducts();

    List<Product> getHotProducts();

    boolean add(Product product, MultipartFile file);

    boolean update(Product product, MultipartFile file);

    boolean delete(Integer id);

    boolean reduceStock(Integer id, Integer number);
}
