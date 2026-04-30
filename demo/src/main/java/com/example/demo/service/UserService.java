package com.example.demo.service;

import com.example.demo.common.Result;

public interface UserService {
    Result<String> login(String username, String password);
}