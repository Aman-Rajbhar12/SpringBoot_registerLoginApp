package RegiLoginApp.service;

import RegiLoginApp.entities.User;


public interface userService {

	public boolean registerUser(User user);
	
	public User loginUser(String email, String password );
}
