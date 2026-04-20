package com.shop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shop.common.PageResult;
import com.shop.entity.Product;
import com.shop.mapper.ProductMapper;
import com.shop.service.ProductService;
import com.shop.util.FileUploadUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductMapper productMapper;

    @Value("${file.upload-path}")
    private String uploadPath;

    @Override
    public PageResult<Product> getPageList(int pageNum, int pageSize) {
        Page<Product> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Product::getPdate);
        Page<Product> result = productMapper.selectPage(page, wrapper);
        return new PageResult<>(result.getTotal(), pageNum, pageSize, result.getRecords());
    }

    @Override
    public List<Product> getAll() {
        return productMapper.selectList(null);
    }

    @Override
    public Product getById(Integer id) {
        return productMapper.selectById(id);
    }

    @Override
    public List<Product> searchByName(String pname) {
        return productMapper.selectByPname(pname);
    }

    @Override
    public List<Product> getNewProducts() {
        return productMapper.selectNewProducts();
    }

    @Override
    public List<Product> getHotProducts() {
        return productMapper.selectHotProducts();
    }

    @Override
    @Transactional
    public boolean add(Product product, MultipartFile file) {
        if (file != null && !file.isEmpty()) {
            String fileName = FileUploadUtil.uploadFile(file, uploadPath);
            product.setPic(fileName);
        }
        product.setPdate(LocalDateTime.now());
        return productMapper.insert(product) > 0;
    }

    @Override
    @Transactional
    public boolean update(Product product, MultipartFile file) {
        if (file != null && !file.isEmpty()) {
            Product oldProduct = productMapper.selectById(product.getId());
            if (oldProduct != null && oldProduct.getPic() != null) {
                FileUploadUtil.deleteFile(uploadPath, oldProduct.getPic());
            }
            String fileName = FileUploadUtil.uploadFile(file, uploadPath);
            product.setPic(fileName);
        }
        return productMapper.updateById(product) > 0;
    }

    @Override
    @Transactional
    public boolean delete(Integer id) {
        Product product = productMapper.selectById(id);
        if (product != null && product.getPic() != null) {
            FileUploadUtil.deleteFile(uploadPath, product.getPic());
        }
        return productMapper.deleteById(id) > 0;
    }

    @Override
    @Transactional
    public boolean reduceStock(Integer id, Integer number) {
        return productMapper.reduceNumber(id, number) > 0;
    }
}
