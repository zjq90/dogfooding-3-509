package com.shop.entity;

import lombok.Data;

@Data
public class User {
    private Integer uid;
    private String username;
    private String password;
    private String realname;
    private String email;
    private String phone;
    private String addr;
}
