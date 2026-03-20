package com.fnb.usermanagementService.service;

import com.fnb.usermanagementService.dto.request.LoginRequest;
import com.fnb.usermanagementService.dto.request.RegisterRequest;
import com.fnb.usermanagementService.dto.response.LoginResponse;


public interface UserService {

    public String register(RegisterRequest request);

    public LoginResponse login(LoginRequest request);


}
