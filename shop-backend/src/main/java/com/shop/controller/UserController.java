package com.shop.controller;

import com.shop.common.Result;
import com.shop.entity.User;
import com.shop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody User user, HttpSession session) {
        User loginUser = userService.login(user.getUsername(), user.getPassword());
        if (loginUser == null) {
            return Result.error("用户名或密码错误");
        }
        session.setAttribute("user", loginUser);
        Map<String, Object> data = new HashMap<>();
        data.put("user", loginUser);
        data.put("token", session.getId());
        return Result.success(data);
    }

    @PostMapping("/register")
    public Result<Void> register(@RequestBody User user) {
        boolean success = userService.register(user);
        if (!success) {
            return Result.error("用户名已存在");
        }
        return Result.success();
    }

    @PostMapping("/logout")
    public Result<Void> logout(HttpSession session) {
        session.removeAttribute("user");
        session.invalidate();
        return Result.success();
    }

    @GetMapping("/list")
    public Result<List<User>> list() {
        return Result.success(userService.listUser());
    }

    @GetMapping("/{uid}")
    public Result<User> getById(@PathVariable Integer uid) {
        return Result.success(userService.getById(uid));
    }

    @PutMapping
    public Result<Void> update(@RequestBody User user) {
        boolean success = userService.update(user);
        return success ? Result.success() : Result.error("更新失败");
    }

    @DeleteMapping("/{uid}")
    public Result<Void> delete(@PathVariable Integer uid) {
        boolean success = userService.delete(uid);
        return success ? Result.success() : Result.error("删除失败");
    }
}
