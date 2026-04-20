package com.shop.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class OrderDTO {

    @NotBlank(message = "收货人姓名不能为空")
    private String name;

    @NotBlank(message = "联系电话不能为空")
    private String phone;

    private String remark;

    @NotBlank(message = "邮编不能为空")
    private String post;

    @NotBlank(message = "收货地址不能为空")
    private String address;
}
