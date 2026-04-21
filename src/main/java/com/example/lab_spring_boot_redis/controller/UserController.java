package com.example.lab_spring_boot_redis.controller;

import com.example.lab_spring_boot_redis.dto.UserDtoRequest;
import com.example.lab_spring_boot_redis.entity.User;
import com.example.lab_spring_boot_redis.service.UserService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/users")
public class UserController {
    private final UserService userService;
    @GetMapping
    public ResponseEntity<List<User>> findAll(){
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> findById(@PathVariable Integer id){
        return ResponseEntity.ok(userService.findById(id));
    }

    @PostMapping()
    public ResponseEntity<User> create(@RequestBody UserDtoRequest user){
        return ResponseEntity.ok(userService.create(user));
    }

    @PostMapping("/save-fast")
    public ResponseEntity<Void> createFast(@RequestBody UserDtoRequest userDtoRequest){
        userService.createFast(userDtoRequest);
        return ResponseEntity.ok().build();
    }
}
