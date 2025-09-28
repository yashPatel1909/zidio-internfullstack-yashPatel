package com.zidio.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidio.dto.RecruiterDTO;
import com.zidio.dto.StudentDTO;
import com.zidio.entity.Recruiter;
import com.zidio.repository.RecruiterRepository;
import com.zidio.service.RecruiterService;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {

	@Autowired
	private RecruiterService  recruiterService;
	
	@Autowired 
	private RecruiterRepository recruiterRepository;
	

	@PostMapping
	public ResponseEntity<RecruiterDTO> createOrUpdateRecruiter(@RequestBody RecruiterDTO dto){
		return ResponseEntity.ok(recruiterService.createOrUpdateRecruiter(dto));
	}
	
	
	@GetMapping("/email/{email}")
	public	ResponseEntity <RecruiterDTO> getByEmail(@PathVariable String email){
		return ResponseEntity.ok(recruiterService.getRecruiterByEmail(email));
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity <RecruiterDTO> getById(@PathVariable Long id){
		return ResponseEntity.ok(recruiterService.getRecruiterById(id));
	}
	
	@GetMapping("internal/count")
	public ResponseEntity<Long> countRecruiters(){
		return ResponseEntity.ok(recruiterRepository.count());
		}
	
}
