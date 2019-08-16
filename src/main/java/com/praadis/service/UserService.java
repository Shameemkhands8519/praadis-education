package com.praadis.service;

import com.praadis.bean.User;
import com.praadis.generic.GenericService;

public interface UserService extends GenericService<User> {

	boolean authenticate(String email, String password);
	
	User findByEmail(String email);
	
}
