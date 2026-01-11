package com.database.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.database.entities.User;
import com.database.service.Userservice;

@org.springframework.stereotype.Controller
public class Controller {
	@Autowired
	private Userservice service;
	
	@GetMapping("/home")
	public String home() {
		return "home";
	}
	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}
	
	@GetMapping("/Register")
	public String Register() {
		return"Register";
	
		
	}
	@GetMapping("/courses")
	public String courses() {
		return "Courses";
	}
	
	@GetMapping("/roadmap")
	public String roadmap() {
		return "roadmap";
	}
	
	@Autowired
	private PasswordEncoder encoder;
	@PostMapping("/doregister")
	public void createuser(@ModelAttribute User user) {
		user.setPassword(encoder.encode(user.getPassword()));
		service.CreateUser(user);
		
	}
	
	@DeleteMapping("/deletebyid/{id}")
	public void delete(@PathVariable("id") int id) {
		service.deletebyid(id);
	}
	
	@GetMapping("/user/{id}")
	public User findbyname(@PathVariable("id") int id) {
		 return service.getbyId(id);
	}
	
	@GetMapping("/alluser")
	public List<User> findall(){
		return service.findallusers();
	}
	
	@DeleteMapping("/deleteall")
	public void deleteall() {
		service.deleteall();
	}
	
	@PutMapping("/update/{id}")
	public void update(@RequestBody User newuser,@PathVariable("id") int  id) {
		newuser.setId(id);
		service.updateuser(newuser, id);
	}
	
	
	
	
	
	

}
