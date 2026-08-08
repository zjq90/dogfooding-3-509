package com.shop.controller;

import com.shop.entity.Admin;
import com.shop.entity.Result;
import com.shop.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*", allowCredentials = "true")
public class AdminController {
    
    @Autowired
    private AdminService adminService;
    
    @PostMapping("/login")
    public Result<Admin> login(@RequestParam String username, 
                               @RequestParam String password,
                               HttpSession session) {
        Admin admin = adminService.login(username, password);
        if (admin == null) {
            return Result.error("用户名或密码错误");
        }
        session.setAttribute("admin", admin);
        session.setAttribute("adminUsername", admin.getUsername());
        return Result.success(admin);
    }
    
    @PostMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        session.invalidate();
        return Result.success();
    }
    
    @GetMapping("/info")
    public Result<Admin> getInfo(HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        if (admin == null) {
            return Result.error(401, "管理员未登录");
        }
        return Result.success(admin);
    }
    
    @GetMapping("/check")
    public Result<Boolean> checkLogin(HttpSession session) {
        Admin admin = (Admin) session.getAttribute("admin");
        return Result.success(admin != null);
    }
}
