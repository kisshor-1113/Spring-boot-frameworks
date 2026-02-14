package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HelloController {

	@GetMapping("/hello")
	public String hello() {
		return "hello world";
	}
	
	@GetMapping("/welcome")
	public String welcome() {
		return "welcome home";
	}
}
