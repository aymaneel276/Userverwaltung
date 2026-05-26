package de.voltevo.uvs.controller;

import java.util.List;

import de.voltevo.uvs.model.User;
import de.voltevo.uvs.service.IUserService;
import de.voltevo.uvs.service.UserService;

public class UserController {
	private IUserService userService;

	public UserController() {
		userService = new UserService();
	}

	public boolean createNewUser(User user) {
		return userService.createUSer(user);	
	}

	public User selectUserByUsername(String username) {
		User user = userService.selectUserByUsername(username);
		return user;
	}

	public List<User> allUser() {
		return userService.selectAllUser();
	}

	public boolean updateUser(User user) {
		return userService.updateUser(user);
	}

	public boolean deleteUserByUsername(String username) {
		return userService.deleteUserByUsername(username);
	}

}
