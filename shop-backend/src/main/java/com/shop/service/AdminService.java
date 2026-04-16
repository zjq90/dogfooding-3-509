package com.shop.service;

import com.shop.dto.LoginDTO;
import com.shop.entity.Admin;

public interface AdminService {

    Admin login(LoginDTO loginDTO);

    Admin getByUsername(String username);
}
