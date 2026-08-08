package com.shop.entity;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Data
public class Cart implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private Set<CartItem> items = new HashSet<>();
    
    private BigDecimal totalAmount = BigDecimal.ZERO;
    
    public void addItem(CartItem item) {
        boolean exists = false;
        for (CartItem cartItem : items) {
            if (cartItem.getProductId().equals(item.getProductId())) {
                cartItem.setQuantity(cartItem.getQuantity() + item.getQuantity());
                exists = true;
                break;
            }
        }
        if (!exists) {
            items.add(item);
        }
        recalculateTotal();
    }
    
    public void removeItem(Integer productId) {
        items.removeIf(item -> item.getProductId().equals(productId));
        recalculateTotal();
    }
    
    public void clear() {
        items.clear();
        totalAmount = BigDecimal.ZERO;
    }
    
    private void recalculateTotal() {
        totalAmount = items.stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
