package com.example.demo;

import org.springframework.context.annotation.ComponentScan;

@ComponentScan
public class HelloService {
	public String sayHello() {
		return "Hello from services";
	}

}

