package com.zidio.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidio.dto.StudentDTO;
import com.zidio.repository.StudentRepository;
import com.zidio.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	@Autowired
	private StudentService studentService;
	
	@Autowired
	private StudentRepository studentRepository;
	
// for studentservice api building provide email and id here accroding to that file
//	sometimes we want to fetch data using email (e.g., login, verification).
//
//	
//	GET /api/Student/email/john@example.com
//	
	
	@GetMapping("/email/{email}")
	public ResponseEntity<StudentDTO>getStudentByEmail(@PathVariable String email){
		return ResponseEntity.ok(studentService.getStudentByEmail(email));
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id){
		return ResponseEntity.ok(studentService.getStudentById(id));
	}
	
//	 Why @PathVariable is used:
//	 When we define a REST API endpoint with dynamic values in the URL (like an ID or email), @PathVariable allows Spring to extract that value and pass it into your controller method.


	
	@PostMapping
	public ResponseEntity<StudentDTO>createOrUpdateStudent(@RequestBody StudentDTO dto){
		return ResponseEntity.ok(studentService.createOrUpdateStudent(dto));
	}
	
	@GetMapping("internal/count")
	public ResponseEntity<Long> countStudents(){
		return ResponseEntity.ok(studentRepository.count());
		}
	
}
