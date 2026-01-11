package com.database.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.database.entities.User;
import com.database.service.Userservice;

@RestController
public class restapi {
	@Autowired
	private Userservice service;
	//create user
	@PostMapping("/dologin")
	public void createuser(@RequestBody User user) {
		service.CreateUser(user);
	}
	
	//update user
	@PutMapping("/update/{id}")
	public void updateuser(@RequestBody User newuser,@PathVariable("id") int id) {
		User getbyId = service.getbyId(id);
		if(getbyId==null) {
			throw new UsernameNotFoundException("user not found");
		}
			else {
		newuser.setId(id);
		service.updateuser(newuser, id);
			}
	}
	
	// get all users
	@GetMapping("/allusers")
	public List<User> getall(){
	 return service.findallusers();
	}
	// gettheuserbyid
	@GetMapping("/user/{id}")
	public User getbyid(@PathVariable("id") int id) {
		return service.getbyId(id);
	}
	
	//deltebyid
	@DeleteMapping("/delete/{id}")
	public void deletebyid(@PathVariable("id") int id) {
		service.deletebyid(id);
	}
	
	//deleteallusers
	@DeleteMapping("/deleteall")
	public void deleteall() {
		service.deleteall();
	}
	
	

}
