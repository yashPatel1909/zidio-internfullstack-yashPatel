package com.zidio.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zidio.entity.User;


// use of JPA (connect db to service layer jpa will create a repository for authentication part) we extend jpa for it 

public interface UserRepository extends JpaRepository<User, Long> {

	// make custome query method
	Optional<User> findByEmail(String email);
	List<User> findAllByEmail(String email);

	
	
}
