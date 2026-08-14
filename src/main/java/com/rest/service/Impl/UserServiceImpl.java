package com.rest.service.Impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rest.dto.UserDto;
import com.rest.entity.User;
import com.rest.repo.UserRepository;
import com.rest.request.LoginRequest;
import com.rest.request.RegisterRequest;
import com.rest.service.UserService;
@Service
public class UserServiceImpl implements UserService {
	
	private final ModelMapper mapper;
	@Autowired
	private UserRepository urepo;

	UserServiceImpl(ModelMapper mapper) {
		this.mapper = mapper;
	}

	@Override
	public UserDto register(RegisterRequest request) {
		User alreadyExist=urepo.findByEmail(request.getEmail()).orElse(null);
		if(alreadyExist!=null) {
			throw new RuntimeException("user already exist!");	
		}
		
		
		//transfering the data from request to entity
//		User user=new User();
//		user.setName(request.getName());
//		user.setPhone(request.getPhone());
//		user.setEmail(request.getEmail());
//		user.setPassword(request.getPassword());
		User user=mapper.map(request, User.class);
		user=urepo.save(user);
		
		//transfering the data entity to dto :-new user
//		UserDto dto=new UserDto();
//		dto.setUserId(user.getUserId());
//		dto.setName(user.getName());
//		dto.setPhone(user.getPhone());
//		dto.setEmail(user.getEmail());
//		dto.setCreatedAt(user.getCreatedAt());
		UserDto dto=mapper.map(user, UserDto.class);
		return dto;
	}

	@Override
	public UserDto login(LoginRequest request) {
		//email validation
		User alreadyExists=urepo.findByEmail(request.getEmail()).orElseThrow(()->new RuntimeException("user not found"));
		//password validation
		if(!alreadyExists.getPassword().equals(request.getPassword())) {
			new RuntimeException("Incorrect password");
		}
		
//		UserDto dto=new UserDto();
//		dto.setUserId(alreadyExists.getUserId());
//		dto.setName(alreadyExists.getName());
//		dto.setPhone(alreadyExists.getPhone());
//		dto.setEmail(alreadyExists.getEmail());
//		dto.setCreatedAt(alreadyExists.getCreatedAt());
		UserDto dto=mapper.map(alreadyExists, UserDto.class);
		return dto;
	}

	@Override
	public UserDto getUserById(Integer userId) {
		Optional<User> uid=urepo.findById(userId);
		
		if(uid.isPresent()) {
			return mapper.map(uid.get(),UserDto.class);			
		}
		return null;
	}

	@Override
	public List<UserDto> getAll() {
		List<User> uList=urepo.findAll();
		List<UserDto> dtoList=
		uList.stream()
		.map(u->new UserDto()).collect(Collectors.toList());
		return dtoList;
	}

}
