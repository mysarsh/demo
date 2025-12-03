package com.example.demo.Services;
import java.util.ArrayList;
import java.util.Arrays;
import org.springframework.stereotype.Service;

import com.example.demo.Models.User;
@Service
public class UserService {

    private ArrayList<User> userList = new ArrayList<User>(Arrays.asList(
            new User("Tarek","tarek123","Tarek@gmail.com"),
            new User("Saleh","saleh111","s@hotmail.com")
    ));

    public ArrayList<User> getUserList() {
        return this.userList;
    }

    public boolean addUserToUserList (User user) {
        return userList.add(user);
    }

    public boolean deleteUserByUsername(String userName) {
        return userList.removeIf(user -> user.getUserName().equals(userName));
    }

    public boolean updateUserByUsername(String userName, User updatedUser) {
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getUserName().equals(userName)) {
                userList.set(i, updatedUser);
                return true;
            }
        }
        return false;
    }

}