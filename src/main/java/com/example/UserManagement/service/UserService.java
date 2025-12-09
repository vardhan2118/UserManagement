package com.example.UserManagement.service;

import java.util.List;
import com.example.UserManagement.model.User;

public interface UserService {

	User saveUser(User user);

	List<User> getAllUsers();

	User getUserById(Long id);

	User updateUser(Long id, User user);

	void deleteUser(Long id);
}
