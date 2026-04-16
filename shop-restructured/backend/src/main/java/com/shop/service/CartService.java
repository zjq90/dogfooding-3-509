package com.shop.service;

import com.shop.entity.Cart;
import com.shop.entity.CartItem;
import com.shop.entity.Product;

public interface CartService {
    
    Cart addToCart(Cart cart, Product product, Integer quantity);
    
    Cart removeFromCart(Cart cart, Integer productId);
    
    Cart clearCart(Cart cart);
    
    CartItem convertToCartItem(Product product, Integer quantity);
}
