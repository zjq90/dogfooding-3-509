package com.shop.controller;

import com.shop.entity.Result;
import com.shop.entity.User;
import com.shop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*", allowCredentials = "true")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/login")
    public Result<User> login(@RequestParam String username, 
                              @RequestParam String password,
                              HttpSession session) {
        User user = userService.login(username, password);
        if (user == null) {
            return Result.error("用户名或密码错误");
        }
        session.setAttribute("user", user);
        session.setAttribute("username", user.getUsername());
        return Result.success(user);
    }
    
    @PostMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        session.invalidate();
        return Result.success();
    }
    
    @PostMapping("/register")
    public Result<Integer> register(@Valid @RequestBody User user) {
        User existUser = userService.getByUsername(user.getUsername());
        if (existUser != null) {
            return Result.error("用户名已存在");
        }
        int result = userService.register(user);
        return Result.success(result);
    }
    
    @GetMapping("/info")
    public Result<User> getInfo(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return Result.error(401, "用户未登录");
        }
        return Result.success(user);
    }
    
    @GetMapping("/session")
    public Result<String> getSessionUser(HttpSession session) {
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return Result.error(401, "用户未登录");
        }
        return Result.success(username);
    }
}
