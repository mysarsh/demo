package com.example.demo.Controllers;

import java.util.List;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.Models.User;
import com.example.demo.Services.UserService;
@RestController
public class UserController {

    @Autowired
    UserService service;

    @RequestMapping("/users")
    public ArrayList<User> getAllUsers(){
        return service.getUserList();
    }

    @RequestMapping(method= RequestMethod.POST, value="/users")
    public boolean addUser(@RequestBody User user) {
        return service.addUserToUserList(user);
    }

    @RequestMapping(method=RequestMethod.DELETE,value="/users/{userName}")
    public boolean deleteUser(@PathVariable String userName) {//delete with username from the UserService arrayList
        return service.deleteUserByUsername(userName);
    }

    @RequestMapping(method = RequestMethod.PUT, value="/users/{userName}")
    public boolean updateUser(@RequestBody User user,@PathVariable String userName) {
        return service.updateUserByUsername(userName, user);
    }



}