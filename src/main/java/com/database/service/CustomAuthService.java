package com.database.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.database.Repository.UserRepository;
import com.database.entities.User;

@Service
public class CustomAuthService  implements UserDetailsService{
	@Autowired
	private UserRepository repo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = repo.findByName(username);
		if(user==null) {
			throw new UsernameNotFoundException("user not found");
			
		}
		return new org.springframework.security.core.userdetails.User(user.getName(),user.getPassword(),List.of(new SimpleGrantedAuthority("ROLE_USER")));
	}
	
	
	

}
