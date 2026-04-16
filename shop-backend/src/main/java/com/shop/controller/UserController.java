package com.shop.controller;

import com.shop.common.Result;
import com.shop.dto.LoginDTO;
import com.shop.entity.User;
import com.shop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestBody LoginDTO loginDTO, HttpSession session) {
        User user = userService.login(loginDTO);
        if (user != null) {
            session.setAttribute("frontUser", user.getUsername());
            session.setAttribute("frontUserId", user.getId());
            return Result.success("登录成功", user);
        }
        return Result.error("用户名或密码错误");
    }

    @GetMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        session.removeAttribute("frontUser");
        session.removeAttribute("frontUserId");
        return Result.success("退出成功", null);
    }

    @PostMapping("/register")
    public Result<Void> register(@RequestBody User user) {
        boolean success = userService.register(user);
        if (success) {
            return Result.success("注册成功", null);
        }
        return Result.error("用户名已存在");
    }

    @GetMapping("/info")
    public Result<User> getUserInfo(HttpSession session) {
        String username = (String) session.getAttribute("frontUser");
        if (username == null) {
            return Result.error(401, "未登录");
        }
        User user = userService.getByUsername(username);
        return Result.success(user);
    }

    @PutMapping("/update")
    public Result<Void> updateUserInfo(@RequestBody User user, HttpSession session) {
        String username = (String) session.getAttribute("frontUser");
        if (username == null) {
            return Result.error(401, "未登录");
        }
        boolean success = userService.updateUserInfo(user);
        if (success) {
            return Result.success("更新成功", null);
        } else {
            return Result.error("更新失败");
        }
    }

    @GetMapping("/checkLogin")
    public Result<Boolean> checkLogin(HttpSession session) {
        Object frontUser = session.getAttribute("frontUser");
        return Result.success(frontUser != null);
    }
}
