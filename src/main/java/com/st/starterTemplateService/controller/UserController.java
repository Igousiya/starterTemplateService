package com.st.starterTemplateService.controller;

import com.st.starterTemplateService.dto.UserRequest;
import com.st.starterTemplateService.dto.UserResponse;
import com.st.starterTemplateService.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/example")
public class UserController {

    @Autowired
     private UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> process( @RequestBody UserRequest request) {
        System.out.println("User Service is Up");
        return ResponseEntity.ok(userService.process(request));
    }

}
