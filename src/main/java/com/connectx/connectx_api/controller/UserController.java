package com.connectx.connectx_api.controller;

import com.connectx.connectx_api.model.User;
import com.connectx.connectx_api.response.ApiResponse;
import com.connectx.connectx_api.service.IUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/user")
public class UserController {

    private final IUserService userService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addClient(@Valid @RequestBody User user) {
        User theUser = userService.addUser(user);
        return  ResponseEntity.ok(new ApiResponse("Success", theUser));
    }
}
