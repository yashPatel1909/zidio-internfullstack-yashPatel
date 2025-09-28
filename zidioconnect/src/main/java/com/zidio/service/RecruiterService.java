package com.zidio.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio.dto.RecruiterDTO;
import com.zidio.dto.StudentDTO;
import com.zidio.entity.Recruiter;
import com.zidio.entity.Student;
import com.zidio.entity.User;
import com.zidio.repository.RecruiterRepository;

@Service
public class RecruiterService {

	@Autowired 
	private RecruiterRepository recruiterRepository;
	

	
	public RecruiterDTO createOrUpdateRecruiter(RecruiterDTO dto) {
	    Recruiter recruiter;

	    if (dto.id != null) {
	        // Update case
	        recruiter = recruiterRepository.findById(dto.id)
	                .orElseThrow(() -> new RuntimeException("Recruiter not found with id " + dto.id));
	    } else {
	        // Create case
	        recruiter = new Recruiter();
	    }

	    // Map fields from DTO to Entity
	    recruiter.setName(dto.name);
	    recruiter.setEmail(dto.email);
	    recruiter.setPhone(dto.phone);
	    recruiter.setCompanyName(dto.companyName);
	    recruiter.setCompanyDescription(dto.companyDescription);
	    recruiter.setCompanyWebsite(dto.companyWebsite);

	    // Save recruiter
	    Recruiter savedRecruiter = recruiterRepository.save(recruiter);

	    return mapDTO(savedRecruiter);
	}

	private RecruiterDTO mapDTO(Recruiter recruiter) {
	    return new RecruiterDTO(
	            recruiter.getId(),
	            recruiter.getName(),
	            recruiter.getEmail(),
	            recruiter.getPhone(),
	            recruiter.getCompanyName(),
	            recruiter.getCompanyDescription(),
	            recruiter.getCompanyWebsite()
	    );
	}
	
	public RecruiterDTO getRecruiterByEmail(String email) {
		Recruiter recruiter = recruiterRepository.findByEmail(email);
		if(recruiter == null)return null;
		return new RecruiterDTO(
				recruiter.getId(),
				recruiter.getName(),
				recruiter.getEmail(),
				recruiter.getPhone(),
				recruiter.getCompanyName(),
				recruiter.getCompanyDescription(),
				recruiter.getCompanyWebsite());
	}
	
	public RecruiterDTO getRecruiterById(Long id) {
		Optional<Recruiter> optionalRecruiter = recruiterRepository.findById(id);
		if(!optionalRecruiter.isPresent())return null;
	    Recruiter recruiter = optionalRecruiter.get(); // use DB entity

		return new RecruiterDTO(recruiter.getId(),
				recruiter.getName(),
				recruiter.getEmail(),
				recruiter.getPhone(),
				recruiter.getCompanyName(),
				recruiter.getCompanyDescription(),
				recruiter.getCompanyWebsite());
		
	}
	
}
