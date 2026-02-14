package com.example.demo;

import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService userService;
	
	public UserController(UserService userService)
	{
		this.userService = userService;
	}
	
	@PostMapping
	public UserResponseDto createUser(@Valid @RequestBody UserRequestDto dto)
	{
		return userService.createUser(dto);
	}
}
