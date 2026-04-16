package com.shop.service;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.shop.entity.Product;
import com.shop.mapper.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Set;

@Service
public class ProductService {

    @Autowired
    private ProductMapper productMapper;

    public PageInfo<Product> listProduct(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Product> list = productMapper.listProduct();
        return new PageInfo<>(list);
    }

    public Product getById(Integer pid) {
        return productMapper.selectByPrimaryKey(pid);
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean add(Product product) {
        product.setPdate(new Date());
        return productMapper.insertSelective(product) > 0;
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean update(Product product) {
        return productMapper.updateByPrimaryKeySelective(product) > 0;
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean delete(Integer pid) {
        return productMapper.deleteByPrimaryKey(pid) > 0;
    }

    public List<Product> findByPname(String pname) {
        return productMapper.findByPname(pname);
    }

    public List<Product> listNewProducts() {
        return productMapper.listNewProducts();
    }

    public List<Product> listHotProducts() {
        return productMapper.listHotProducts();
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean batchSubtractStock(Set<Product> products) {
        return productMapper.batchSubtractStock(products) > 0;
    }
}
