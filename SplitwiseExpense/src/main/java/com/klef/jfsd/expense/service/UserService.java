package com.klef.jfsd.expense.service;

import java.util.List;

import com.klef.jfsd.expense.model.User;

public interface UserService {

    User register(User user);

    User login(String email, String password);

    List<User> getAllUsers();
}

