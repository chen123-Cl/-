package com.jlwl.controller.auth;

import com.jlwl.common.result.Result;
import com.jlwl.entity.SysUser;
import com.jlwl.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private SysUserService userService;

    @PostMapping("/wx-login")
    public Result<?> wxLogin(@RequestBody Map<String, String> params) {
        String code = params.get("code");
        if (code == null || code.isEmpty()) {
            return Result.error("code不能为空");
        }
        Map<String, Object> data = userService.wxLogin(code);
        return Result.ok(data);
    }

    @PostMapping("/account-login")
    public Result<?> accountLogin(@RequestBody Map<String, String> params) {
        String username = params.get("username");
        String password = params.get("password");
        if (username == null || password == null) {
            return Result.error("用户名和密码不能为空");
        }
        Map<String, Object> data = userService.accountLogin(username, password);
        return Result.ok(data);
    }

    @GetMapping("/info")
    public Result<?> info(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("userId");
        SysUser user = userService.getById(userId);
        if (user == null) {
            return Result.error("用户不存在");
        }
        user.setPassword(null);
        return Result.ok(user);
    }

    @PostMapping("/wx-bind")
    public Result<?> wxBind(@RequestBody Map<String, String> params) {
        String openid = params.get("openid");
        String username = params.get("username");
        String password = params.get("password");

        SysUser user = userService.findByUsername(username);
        if (user == null) {
            return Result.error("用户名不存在");
        }
        if (!user.getPassword().equals(password)) {
            return Result.error("密码错误");
        }
        user.setOpenid(openid);
        userService.updateById(user);
        return Result.ok("绑定成功");
    }
}
