package com.ithema.controller;

import com.ithema.common.Result;
import com.ithema.dto.LoginDTO;
import com.ithema.entity.SysUser;
import com.ithema.service.SysUserService;
import com.ithema.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@CrossOrigin
public class LoginController {

    private final SysUserService sysUserService;

    @PostMapping("/login")
    public Result login(@RequestBody LoginDTO dto) {

        SysUser user = sysUserService.login(dto);

        if (user == null) {

            return Result.error("用户名或密码错误");
        }

        String token = JwtUtil.createToken(
                user.getId(),
                user.getUsername()
        );

        Map<String, Object> data = new HashMap<>();

        data.put("token", token);
        data.put("user", user);

        return Result.success(data);
    }
}