package com.shop.mapper;

import com.shop.entity.Admin;
import org.apache.ibatis.annotations.Param;

public interface AdminMapper {
    Admin login(@Param("username") String username, @Param("password") String password);
}
