package com.stefanycampanhoni.aulasfullstack.controllers;

import com.stefanycampanhoni.aulasfullstack.models.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "usuers/")
public class UserController {

    @GetMapping(path = "/{id}")
    public String findById(@PathVariable Long id) {
        return "boo!";
    }

    @GetMapping(path = "")
    public ResponseEntity<?> findAll() {
        User user1 = new User(1L, "Stef", "000.000.000-00", "senhasecreta123", "scampanhoni@gmail.com");
        User user2 = new User(2L, "Carol", "000.000.000-00", "senhasecreta123", "carol@gmail.com");
        List<User> userNames = List.of(user1, user2);

        return ResponseEntity.ok(userNames);
    }
}
