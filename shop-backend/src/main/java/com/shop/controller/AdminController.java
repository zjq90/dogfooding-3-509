package com.shop.controller;

import com.shop.common.Result;
import com.shop.entity.Admin;
import com.shop.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Admin admin, HttpSession session) {
        Admin loginAdmin = adminService.login(admin.getUsername(), admin.getPassword());
        if (loginAdmin == null) {
            return Result.error("用户名或密码错误");
        }
        session.setAttribute("admin", loginAdmin);
        Map<String, Object> data = new HashMap<>();
        data.put("admin", loginAdmin);
        data.put("token", session.getId());
        return Result.success(data);
    }

    @PostMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        session.removeAttribute("admin");
        session.invalidate();
        return Result.success();
    }
}
