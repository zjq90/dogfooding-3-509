package com.shop.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.shop.entity.Product;
import com.shop.mapper.ProductMapper;
import com.shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {
    
    @Autowired
    private ProductMapper productMapper;
    
    @Override
    @Transactional(readOnly = true)
    public List<Product> listAll() {
        return productMapper.selectAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public PageInfo<Product> listByPage(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Product> list = productMapper.selectAll();
        return new PageInfo<>(list);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Product getById(Integer productId) {
        return productMapper.selectByPrimaryKey(productId);
    }
    
    @Override
    public int add(Product product) {
        return productMapper.insert(product);
    }
    
    @Override
    public int update(Product product) {
        return productMapper.updateByPrimaryKeySelective(product);
    }
    
    @Override
    public int delete(Integer productId) {
        return productMapper.deleteByPrimaryKey(productId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Product> searchByName(String productName) {
        return productMapper.selectByName(productName);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Product> listNewProducts(Integer limit) {
        return productMapper.selectNewProducts(limit);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Product> listHotProducts(Integer limit) {
        return productMapper.selectHotProducts(limit);
    }
    
    @Override
    public boolean reduceStock(Integer productId, Integer quantity) {
        return productMapper.reduceStock(productId, quantity) > 0;
    }
}
