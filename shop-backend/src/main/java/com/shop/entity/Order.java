package com.shop.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class Order {
    private Integer fid;
    private String name;
    private String phone;
    private String remark;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date date;
    private Double total;
    private String post;
    private String address;
    private Integer uid;
    private Integer status;
    private List<OrderItem> orderItems;
}
