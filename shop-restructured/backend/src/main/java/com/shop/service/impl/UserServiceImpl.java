package com.shop.service.impl;

import com.shop.entity.User;
import com.shop.mapper.UserMapper;
import com.shop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserMapper userMapper;
    
    @Override
    @Transactional(readOnly = true)
    public User login(String username, String password) {
        return userMapper.selectByUsernameAndPassword(username, password);
    }
    
    @Override
    @Transactional(readOnly = true)
    public User getById(Integer userId) {
        return userMapper.selectByPrimaryKey(userId);
    }
    
    @Override
    public int register(User user) {
        return userMapper.insert(user);
    }
    
    @Override
    public int update(User user) {
        return userMapper.updateByPrimaryKeySelective(user);
    }
    
    @Override
    @Transactional(readOnly = true)
    public User getByUsername(String username) {
        return userMapper.selectByUsername(username);
    }
}
