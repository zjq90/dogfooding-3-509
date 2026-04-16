package com.shop.service;

import com.shop.entity.Admin;
import com.shop.mapper.AdminMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminService {

    @Autowired
    private AdminMapper adminMapper;

    public Admin login(String username, String password) {
        return adminMapper.login(username, password);
    }
}
