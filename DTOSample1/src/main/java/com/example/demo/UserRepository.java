package com.example.demo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long>{
	
	//find user by email
  Optional<User> findByEmail(String Email);
  
  //check if email already exists
  	boolean existsByEmail(String Email);
}
