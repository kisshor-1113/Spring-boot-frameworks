package com.example.demo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long>{
	
	// Find user by email
	Optional<User> findByEmail(String email);
	
	// Check if email already exists
	boolean existsByEmail(String email);
	

}
