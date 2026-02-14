package com.example.demo;

import org.apache.catalina.User;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class UserController {
	
	@PostMapping("/user")
	public String createUser(@RequestBody User user) {
		return "user created: " + user.getName()+", Age:" +user.getAge();
		
	}
	

}
