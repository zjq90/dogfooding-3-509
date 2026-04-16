package com.shop.service.impl;

import com.shop.entity.Admin;
import com.shop.mapper.AdminMapper;
import com.shop.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AdminServiceImpl implements AdminService {
    
    @Autowired
    private AdminMapper adminMapper;
    
    @Override
    @Transactional(readOnly = true)
    public Admin login(String username, String password) {
        return adminMapper.selectByUsernameAndPassword(username, password);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Admin getById(Integer adminId) {
        return adminMapper.selectByPrimaryKey(adminId);
    }
}
