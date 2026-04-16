package com.shop.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class Order implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Integer orderId;
    
    @NotBlank(message = "收货人姓名不能为空")
    @Size(max = 20, message = "收货人姓名长度不能超过20")
    private String receiverName;
    
    @NotBlank(message = "联系电话不能为空")
    @Size(max = 20, message = "联系电话长度不能超过20")
    private String phone;
    
    @Size(max = 20, message = "备注长度不能超过20")
    private String remark;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
    
    @NotNull(message = "订单总金额不能为空")
    private BigDecimal totalAmount;
    
    @Size(max = 20, message = "邮编长度不能超过20")
    private String postalCode;
    
    @NotBlank(message = "收货地址不能为空")
    @Size(max = 20, message = "收货地址长度不能超过20")
    private String address;
    
    private Integer status;
    
    private Integer userId;
    
    private List<OrderItem> orderItems;
}
