package com.praadis.service;

import com.praadis.bean.User;
import com.praadis.generic.GenericService;

public interface UserService extends GenericService<User> {

	boolean authenticate(String userId, String password);
	
	User findByUserId(String userId);
	
}
