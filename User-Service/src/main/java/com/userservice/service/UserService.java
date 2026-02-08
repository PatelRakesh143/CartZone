package com.userservice.service;

import java.util.List;

import com.userservice.model.User;

public interface UserService {

	User createUser(User user);

	User getUserById(Long id);

	List<User> getAllUsers();
}
