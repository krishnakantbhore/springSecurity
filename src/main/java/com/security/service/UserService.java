package com.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.security.dao.UserDao;
import com.security.model.Users;

@Service
public class UserService {

	
	@Autowired
	UserDao userDao;
	
	@Autowired
	PasswordEncoder encode;
	public Users saveUser(Users user) {
		user.setPassword(encode.encode(user.getPassword()));
		return userDao.save(user);
	}
}
