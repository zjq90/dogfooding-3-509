package com.shop.entity;

import lombok.Data;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Data
public class User implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Integer userId;
    
    @NotBlank(message = "用户名不能为空")
    @Size(max = 255, message = "用户名长度不能超过255")
    private String username;
    
    @NotBlank(message = "密码不能为空")
    @Size(max = 255, message = "密码长度不能超过255")
    private String password;
    
    @Size(max = 255, message = "真实姓名长度不能超过255")
    private String realName;
    
    @Email(message = "邮箱格式不正确")
    @Size(max = 255, message = "邮箱长度不能超过255")
    private String email;
    
    @Size(max = 255, message = "电话长度不能超过255")
    private String phone;
    
    @Size(max = 255, message = "地址长度不能超过255")
    private String address;
}
