package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
public class Numbers{
@GetMapping("/num/{n1}/{n2}")
public int number(@PathVariable int n1,@PathVariable int n2) {
	return n1+n2;
}

}
