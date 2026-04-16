package com.shop.entity;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class CartItem implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Integer productId;
    
    private String productName;
    
    private BigDecimal price;
    
    @NotNull(message = "商品数量不能为空")
    private Integer quantity;
    
    private String picture;
    
    @Override
    public int hashCode() {
        return productId != null ? productId.hashCode() : 0;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CartItem cartItem = (CartItem) obj;
        return productId != null && productId.equals(cartItem.productId);
    }
}
