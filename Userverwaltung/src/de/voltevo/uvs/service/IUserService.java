package de.voltevo.uvs.service;

import java.util.List;

import de.voltevo.uvs.model.User;

public interface IUserService {
	
	boolean createUSer(User user); 
	User selectUserByUsername(String username);
	List<User> selectAllUser();
	boolean updateUser(User user);
	boolean deleteUserByUsername(String username);
	
	

}
