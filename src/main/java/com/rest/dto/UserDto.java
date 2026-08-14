package com.rest.dto;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import lombok.Data;

@Data
public class UserDto {
	
    private Integer userId;
	
	private String name;
	
	private String phone;
	
	private String email;
	
	private LocalDateTime createdAt;

}
