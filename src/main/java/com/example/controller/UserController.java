// 3
package com.example.controller;

import org.springframework.stereotype.Controller;
import com.example.service.UserService;

import java.util.List;

@Controller
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Jo bhi hamare application ko use kar rha hai, we want ke wo users create kar ske and dusri functionality is ke wo list bhi kar sake sare users ko
    public void createUser(String name){
         userService.addUser(name);
        System.out.println("User added: " + name);
    }

    // listing users
    public void listUser(){
        List<String> users = userService.getAllUsers();
        System.out.println("All Users; " + users);
    }
}
