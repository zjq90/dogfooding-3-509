package com.shop.service;

import com.shop.entity.User;
import com.shop.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    public User login(String username, String password) {
        return userMapper.login(username, password);
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean register(User user) {
        User existUser = userMapper.findByUsername(user.getUsername());
        if (existUser != null) {
            return false;
        }
        return userMapper.insertSelective(user) > 0;
    }

    public List<User> listUser() {
        return userMapper.listUser();
    }

    public User getById(Integer uid) {
        return userMapper.selectByPrimaryKey(uid);
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean update(User user) {
        return userMapper.updateByPrimaryKeySelective(user) > 0;
    }

    @Transactional(rollbackFor = Exception.class)
    public boolean delete(Integer uid) {
        return userMapper.deleteByPrimaryKey(uid) > 0;
    }
}
