package com.profilemanagement.controller;

import com.profilemanagement.dao.UserDAO;
import com.profilemanagement.model.User;

import java.util.List;

public class UserController {

    private UserDAO userDAO = new UserDAO();

    // Add new user
    public boolean addUser(String name, String email, String password) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        return userDAO.insertUser(user);
    }

    // Show all users
    public void showAllUsers() {
        List<User> users = userDAO.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("No users found in the database yet.");
        } else {
            System.out.println("\n--- All User Profiles ---");
            for (User u : users) {
                System.out.println(u);
            }
        }
    }

    // Show user by ID
    public void showUserById(int id) {
        User user = userDAO.getUserById(id);
        if (user != null) {
            System.out.println("\n--- Your Profile (ID: " + id + ") ---");
            System.out.println(user);
        } else {
            System.out.println(" User with ID " + id + " not found!");
        }
    }
}