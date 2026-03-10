package com.example.Message.Controller;

import com.example.Message.Dto.UserDto;
import com.example.Message.Entity.User;
import com.example.Message.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/Home")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("/CreateAccount")
    public void createAccount(@RequestBody UserDto userDto){
        userService.createAccount(userDto);
    }

    @GetMapping("/GetAllUsers")
    public List<String> getAllUsers(){
        return userService.getAllUsers();
    }
    @PostMapping("/login")
    public boolean login(@RequestBody UserDto userDto){
        return userService.login(userDto);
    }
}
