package com.example.demo.repositry;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.AppUser;

public interface UserRepositry extends JpaRepository<AppUser, Integer> {
	
	Optional<AppUser> findByName(String name);
	
}
