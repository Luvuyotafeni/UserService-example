package com.fnb.usermanagementService.controller;


import com.fnb.usermanagementService.dto.request.LoginRequest;
import com.fnb.usermanagementService.dto.response.LoginResponse;
import com.fnb.usermanagementService.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {



    private final UserService userService;

    @PostMapping
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request){

        LoginResponse response = userService.login(request);
        return ResponseEntity.ok(response);
    }



}
