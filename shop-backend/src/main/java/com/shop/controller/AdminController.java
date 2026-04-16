package com.shop.controller;

import com.shop.common.Result;
import com.shop.dto.LoginDTO;
import com.shop.entity.Admin;
import com.shop.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public Result<Admin> login(@RequestBody LoginDTO loginDTO, HttpSession session) {
        Admin admin = adminService.login(loginDTO);
        if (admin != null) {
            session.setAttribute("adminUser", admin.getUsername());
            return Result.success("登录成功", admin);
        }
        return Result.error("用户名或密码错误");
    }

    @GetMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        session.removeAttribute("adminUser");
        return Result.success("退出成功", null);
    }

    @GetMapping("/checkLogin")
    public Result<Boolean> checkLogin(HttpSession session) {
        Object adminUser = session.getAttribute("adminUser");
        return Result.success(adminUser != null);
    }
}
