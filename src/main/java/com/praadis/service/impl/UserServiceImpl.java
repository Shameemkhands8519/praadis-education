package com.praadis.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.praadis.bean.User;
import com.praadis.repository.UserRepository;
import com.praadis.service.UserService;
import com.praadis.utils.Utils;

/**
 * @author shameem
 *
 */
@Service
public class UserServiceImpl extends Utils implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Override
	public User save(User entity) {
		return userRepository.save(entity);
	}

	@Override
	public User update(User entity) {
		return userRepository.save(entity);
	}

	@Override
	public void delete(User entity) {
		userRepository.delete(entity);
	}

	@Override
	public void delete(Integer id) {
		userRepository.delete(id);
	}

	@Override
	public User find(Integer id) {
		return userRepository.findOne(id);
	}

	@Override
	public List<User> findAll() {
		return userRepository.findAll();
	}

	@Override
	public boolean authenticate(String userId, String password) {
		User u = this.findByUserName(userId);
		if (u == null) {
			return false;
		} else {
			if (password.equals(u.getPassword())) {
				user = null;
				user = u;
				return true;
			} else {
				return false;
			}
		}
	}

	private User findByUserName(String userId) {
		return userRepository.findByUserName(userId);
	}

	@Override
	public User findByUserId(String userId) {
		return userRepository.findByUserId(userId);
	}

	@Override
	public void deleteInBatch(List<User> users) {
		userRepository.deleteInBatch(users);
	}

}
