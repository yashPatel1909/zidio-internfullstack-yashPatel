package com.zidio.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zidio.Enum.JobType;
import com.zidio.dto.JobPostDTO;
import com.zidio.repository.JobPostRepository;
import com.zidio.service.JobPostService;

@RestController
@RequestMapping("/api/jobPosts")
public class JobPostController {

	@Autowired
	private JobPostService jobPostService;
	
	@Autowired
	private JobPostRepository jobPostRepository;
	
	@PostMapping
	public ResponseEntity<JobPostDTO> createJob(@RequestBody  JobPostDTO dto){
		return ResponseEntity.ok(jobPostService.postJob(dto));	
	}
	
	@GetMapping("/recruiter")
	public ResponseEntity<List<JobPostDTO>> getByPostedEmail(@RequestParam String email){
		return ResponseEntity.ok(jobPostService.getByPostedByEmail(email));	
	}
	
	@GetMapping("/jobtitle")
	public ResponseEntity<List<JobPostDTO>> getByJobTitle(@RequestParam String jobTitle){
		return ResponseEntity.ok(jobPostService.getByJobTitle(jobTitle));
	}
	
	@GetMapping("/jobType")
	public ResponseEntity<List<JobPostDTO>> getJobType(@RequestParam JobType jobType){
		return ResponseEntity.ok(jobPostService.getByJobType(jobType));
	}
	
	@GetMapping("/companyName")
	public ResponseEntity<List<JobPostDTO>> getByCompanyName(@RequestParam String companyName){
		return ResponseEntity.ok(jobPostService.getByCompanyName(companyName));
	}
	
	@GetMapping("internal/count")
	public ResponseEntity<Long> countJobPosts(){
		return ResponseEntity.ok(jobPostRepository.count());
	}
	
	
}
