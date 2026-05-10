package com.example.login.page.controller;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.login.page.model.User;
@RestController
public class ApiController {

    @GetMapping("/api")
    public String apiMessage() {
        return "Hello from API";
    }
    @GetMapping("/user")
    public String getUser(@RequestParam String name) {
        return "Hello " + name;
    }
    @GetMapping("/user/{id}")
    public String getUserById(@PathVariable int id) {
        return "User ID is " + id;
    }

    @PostMapping("/login")

    public ResponseEntity<String> loginUser(@Valid @RequestBody User user) {

        if(user.getName().equals("Sahil")
                && user.getPassword().equals("1234")) {

            return ResponseEntity.ok("Login Successful");

        } else {

            return ResponseEntity.status(401)
                    .body("Invalid Username or Password");
        }
    }
}