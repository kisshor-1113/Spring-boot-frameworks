package com.example.demo;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class HelloService {

	private final HelloService helloService;
	
	public HelloService(HelloService helloService) {
		this.helloService=helloService;
	}
	
	@GetMapping("/hello")
	public String sayHello() {
		return helloService.sayHello();
	}
}
