package com.shop.entity;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class OrderItem implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Integer itemId;
    
    @NotBlank(message = "商品名称不能为空")
    @Size(max = 20, message = "商品名称长度不能超过20")
    private String productName;
    
    @NotNull(message = "商品价格不能为空")
    private BigDecimal price;
    
    @NotNull(message = "商品数量不能为空")
    private Integer quantity;
    
    private Integer orderId;
    
    private Integer productId;
    
    private Product product;
}
