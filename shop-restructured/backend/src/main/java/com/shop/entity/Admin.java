package com.shop.entity;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;

@Data
public class Admin implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Integer adminId;
    
    @NotBlank(message = "用户名不能为空")
    @Size(max = 255, message = "用户名长度不能超过255")
    private String username;
    
    @NotBlank(message = "密码不能为空")
    @Size(max = 255, message = "密码长度不能超过255")
    private String password;
}
