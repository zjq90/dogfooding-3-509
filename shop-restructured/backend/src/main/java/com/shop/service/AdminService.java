package com.shop.service;

import com.shop.entity.Admin;

public interface AdminService {
    
    Admin login(String username, String password);
    
    Admin getById(Integer adminId);
}
