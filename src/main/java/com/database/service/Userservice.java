package com.database.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.database.Repository.UserRepository;
import com.database.entities.User;

@Service
public class Userservice {

	
	@Autowired
	private UserRepository repo;
	// create user 
	public void  CreateUser(User user) {
		  repo.save(user);
		
	}
	// fetch a user 
	
	public User getbyId(int id) {
		 return repo.findById(id);
	}
	// fetch all user
	public List<User> findallusers(){
		return repo.findAll();
	}
	// deletebyid
	public void deletebyid(int id) {
		repo.deleteById(id);
	}
	// deleteall
	public void deleteall() {
		repo.deleteAll();
	}
	// updateuser
	public User updateuser(User newuser,int id) {
		newuser.setId(id);
		return repo.save(newuser);
	}
}
