package com.rest.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rest.entity.User;
import java.util.List;


public interface UserRepository extends JpaRepository<User, Integer> {
	
	Optional<User>  findByEmail(String email);

}
