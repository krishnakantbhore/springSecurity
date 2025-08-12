package com.security.controller;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.security.dao.UserDao;
import com.security.model.Users;
import com.security.service.UserService;

@RestController
public class HomeController {
	
	@Autowired
	UserService userService;
	
	@Autowired
	UserDao userDao;
	
	@GetMapping("/")
	public String home() {
		return "Welcome to the Home Page!";
	}
	
	
	@PostMapping("/user")
	public Users saveUser(@RequestBody Users user) {
	        
		 System.out.println(userDao.findByUsername("govinda").toString());
		return userService.saveUser(user); // Return the saved user object
	}

}
