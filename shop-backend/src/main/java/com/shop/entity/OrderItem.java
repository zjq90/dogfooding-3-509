package com.shop.entity;

import lombok.Data;

@Data
public class OrderItem {
    private Integer sid;
    private String name;
    private Double price;
    private Integer number;
    private Integer fid;
    private Integer pid;
    private Product product;
}
