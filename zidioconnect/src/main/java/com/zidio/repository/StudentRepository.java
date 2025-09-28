package com.zidio.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zidio.entity.Student;

import java.util.Optional;
public interface StudentRepository extends JpaRepository<Student, Long> {

	Optional<Student> findByEmail(String email);
	Optional<Student> findById(Long id);
	
}
