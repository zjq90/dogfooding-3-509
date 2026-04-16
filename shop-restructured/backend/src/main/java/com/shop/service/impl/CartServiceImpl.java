package com.shop.service.impl;

import com.shop.entity.Cart;
import com.shop.entity.CartItem;
import com.shop.entity.Product;
import com.shop.service.CartService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CartServiceImpl implements CartService {
    
    @Override
    public Cart addToCart(Cart cart, Product product, Integer quantity) {
        if (cart == null) {
            cart = new Cart();
        }
        
        CartItem item = convertToCartItem(product, quantity);
        cart.addItem(item);
        
        return cart;
    }
    
    @Override
    public Cart removeFromCart(Cart cart, Integer productId) {
        if (cart != null) {
            cart.removeItem(productId);
        }
        return cart;
    }
    
    @Override
    public Cart clearCart(Cart cart) {
        if (cart != null) {
            cart.clear();
        }
        return cart;
    }
    
    @Override
    public CartItem convertToCartItem(Product product, Integer quantity) {
        CartItem item = new CartItem();
        item.setProductId(product.getProductId());
        item.setProductName(product.getProductName());
        item.setPrice(product.getSalePrice());
        item.setQuantity(quantity);
        item.setPicture(product.getPicture());
        return item;
    }
}
