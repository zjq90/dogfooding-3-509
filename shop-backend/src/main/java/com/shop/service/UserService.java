package com.shop.service;

import com.shop.dto.LoginDTO;
import com.shop.entity.User;

public interface UserService {

    User login(LoginDTO loginDTO);

    User getByUsername(String username);

    boolean register(User user);

    boolean updateUserInfo(User user);
}
