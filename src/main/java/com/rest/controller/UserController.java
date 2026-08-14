package com.rest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rest.dto.UserDto;
import com.rest.request.LoginRequest;
import com.rest.request.RegisterRequest;
import com.rest.service.UserService;

@RestController      //-->combination of (controller + responsebody)
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserService uservice;
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody RegisterRequest request){
		UserDto dto=uservice.register(request);
		return ResponseEntity.ok(dto);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest request){
		 UserDto dto=uservice.login(request);
		return ResponseEntity.ok(dto);
	}
	
	public ResponseEntity<?> getUserById(Integer userId){
		List<UserDto> dtoList=uservice.getAll();
		return ResponseEntity.ok(dtoList);
	}
	
	

}
