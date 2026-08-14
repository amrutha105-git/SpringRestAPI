package com.rest.service;

import java.util.List;

import com.rest.dto.UserDto;
import com.rest.request.LoginRequest;
import com.rest.request.RegisterRequest;

public interface UserService {
	
	public UserDto register(RegisterRequest request);
	
	public UserDto login(LoginRequest request);
	
	public UserDto getUserById(Integer userId);
	
	public List<UserDto> getAll();

}
