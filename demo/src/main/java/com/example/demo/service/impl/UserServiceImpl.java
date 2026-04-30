package com.example.demo.service.impl;

import com.example.demo.common.Result;
import com.example.demo.security.JwtUtil;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public Result<String> login(String username, String password) {
        // 演示账号：admin / 123456
        if ("admin".equals(username) && "123456".equals(password)) {
            String token = jwtUtil.generateToken(username);
            return Result.success(token);
        }
        return Result.error("用户名或密码错误");
    }
}