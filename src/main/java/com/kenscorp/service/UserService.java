package com.kenscorp.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kenscorp.model.User;

@Repository
public interface UserService extends JpaRepository<User, Long> {
	
	User findByUsername(String username);
	
}