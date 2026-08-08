package com.shop.service;

import com.shop.entity.User;

public interface UserService {
    
    User login(String username, String password);
    
    User getById(Integer userId);
    
    int register(User user);
    
    int update(User user);
    
    User getByUsername(String username);
}
