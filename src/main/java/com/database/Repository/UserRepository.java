package com.database.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.database.entities.User;
import java.util.List;


public interface UserRepository extends JpaRepository<User, Integer>{
	
	public User findByName(String name);
	public User  findById(int id);

}
