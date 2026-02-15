package com.lostfound.auth;

import com.lostfound.models.User;
import com.lostfound.storage.FileHelper;

import java.util.List;

public class AuthService {

    public static User login(String username, String password) {
        List<User> users = FileHelper.getUsers();

        for (User u : users) {
            if (u.getUsername().equals(username) &&
                    u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }
}
