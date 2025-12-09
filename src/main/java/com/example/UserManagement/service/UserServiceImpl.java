package com.example.UserManagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.UserManagement.exception.ResourceNotFoundException;
import com.example.UserManagement.model.User;
import com.example.UserManagement.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Override
	public User saveUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User getUserById(Long id) {
		return userRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
	}

	@Override
	public User updateUser(Long id, User user) {

		User existingUser = getUserById(id);

		existingUser.setName(user.getName());
		existingUser.setEmail(user.getEmail());
		existingUser.setCity(user.getCity());

		return userRepository.save(existingUser);
	}

	@Override
	public void deleteUser(Long id) {

		User existingUser = getUserById(id);
		userRepository.delete(existingUser);
	}
}
