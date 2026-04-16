package com.shop.controller;

import com.shop.entity.Cart;
import com.shop.entity.CartItem;
import com.shop.entity.Product;
import com.shop.entity.Result;
import com.shop.service.CartService;
import com.shop.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*", allowCredentials = "true")
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @Autowired
    private ProductService productService;
    
    private static final String CART_SESSION_KEY = "cart";
    
    @GetMapping
    public Result<Cart> getCart(HttpSession session) {
        Cart cart = (Cart) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new Cart();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return Result.success(cart);
    }
    
    @PostMapping("/add")
    public Result<Cart> addToCart(@RequestParam Integer productId, 
                                  @RequestParam(defaultValue = "1") Integer quantity,
                                  HttpSession session) {
        Product product = productService.getById(productId);
        if (product == null) {
            return Result.error("商品不存在");
        }
        
        if (product.getStockQuantity() < quantity) {
            return Result.error("商品库存不足");
        }
        
        Cart cart = (Cart) session.getAttribute(CART_SESSION_KEY);
        cart = cartService.addToCart(cart, product, quantity);
        session.setAttribute(CART_SESSION_KEY, cart);
        
        return Result.success(cart);
    }
    
    @PostMapping("/remove")
    public Result<Cart> removeFromCart(@RequestParam Integer productId, HttpSession session) {
        Cart cart = (Cart) session.getAttribute(CART_SESSION_KEY);
        cart = cartService.removeFromCart(cart, productId);
        session.setAttribute(CART_SESSION_KEY, cart);
        return Result.success(cart);
    }
    
    @PostMapping("/clear")
    public Result<Cart> clearCart(HttpSession session) {
        Cart cart = (Cart) session.getAttribute(CART_SESSION_KEY);
        cart = cartService.clearCart(cart);
        session.setAttribute(CART_SESSION_KEY, cart);
        return Result.success(cart);
    }
    
    @PostMapping("/update")
    public Result<Cart> updateQuantity(@RequestParam Integer productId, 
                                       @RequestParam Integer quantity,
                                       HttpSession session) {
        if (quantity <= 0) {
            Cart cart = (Cart) session.getAttribute(CART_SESSION_KEY);
            cart = cartService.removeFromCart(cart, productId);
            session.setAttribute(CART_SESSION_KEY, cart);
            return Result.success(cart);
        }
        
        Product product = productService.getById(productId);
        if (product == null) {
            return Result.error("商品不存在");
        }
        
        if (product.getStockQuantity() < quantity) {
            return Result.error("商品库存不足");
        }
        
        Cart cart = (Cart) session.getAttribute(CART_SESSION_KEY);
        cart.removeItem(productId);
        cart = cartService.addToCart(cart, product, quantity);
        session.setAttribute(CART_SESSION_KEY, cart);
        
        return Result.success(cart);
    }
}
