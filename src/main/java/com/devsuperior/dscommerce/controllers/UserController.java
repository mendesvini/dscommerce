package com.devsuperior.dscommerce.controllers;

import com.devsuperior.dscommerce.dto.UserDto;
import com.devsuperior.dscommerce.entities.User;
import com.devsuperior.dscommerce.services.OrderService;
import com.devsuperior.dscommerce.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping(value = "/me")
    public ResponseEntity<UserDto> getUserById(){
        UserDto user = userService.getMe();
        return ResponseEntity.ok(user);
    }
}
