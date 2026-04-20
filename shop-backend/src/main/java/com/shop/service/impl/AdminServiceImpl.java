package com.shop.service.impl;

import com.shop.dto.LoginDTO;
import com.shop.entity.Admin;
import com.shop.mapper.AdminMapper;
import com.shop.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    @Override
    public Admin login(LoginDTO loginDTO) {
        Admin admin = adminMapper.selectByUsername(loginDTO.getUsername());
        if (admin != null && admin.getPassword().equals(loginDTO.getPassword())) {
            return admin;
        }
        return null;
    }

    @Override
    public Admin getByUsername(String username) {
        return adminMapper.selectByUsername(username);
    }
}
