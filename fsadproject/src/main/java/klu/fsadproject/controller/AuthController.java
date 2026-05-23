package klu.fsadproject.controller;

import klu.fsadproject.model.User;
import klu.fsadproject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/login")
    public User login(@RequestBody User request) {
        return service.login(request.getEmail(), request.getPassword());
    }
    
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.save(user);
    }
}