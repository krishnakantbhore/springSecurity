package com.security.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import com.security.controller.HomeController;
import com.security.dao.UserDao;

@Component
public class CustomeUserDetailsService implements UserDetailsService {

 
	
	@Autowired
	UserDao userdao;

    
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
	  
		return userdao.findByUsername(username);
	}

}
