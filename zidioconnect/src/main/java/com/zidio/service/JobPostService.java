package com.zidio.service;

import java.util.List;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio.Enum.JobType;
import com.zidio.dto.JobPostDTO;

import com.zidio.entity.JobPost;
import com.zidio.repository.JobPostRepository;

@Service
public class JobPostService {


    @Autowired
    private JobPostRepository jobPostRepository;

    public JobPostDTO postJob(JobPostDTO dto) {
        JobPost jobPost = new JobPost(
            dto.id,
            dto.jobTitle,
            dto.jobDescription,
            dto.jobLocation,
            dto.companyName,
            dto.jobType,
            dto.postedByEmail,
            dto.postedDate
        );
        JobPost saved = jobPostRepository.save(jobPost);
        return mapToDTO(saved); 
    }

    //It returns a List of JobPost entities where the postedBy.email field matches the input email.
//    Converts the list of JobPost entities into a Java Stream.
//    Streams allow for functional-style operations on collections (like map, filter, etc.).


    public List<JobPostDTO> getByPostedByEmail(String email) {
        return jobPostRepository.findByPostedByEmail(email)
                .stream()
                .map(this::mapToDTO)             //This transforms the list of entities into a list of DTOs.
                .collect(Collectors.toList());  //Collects the transformed stream elements into a List.
                                               //Final result: a list of JobPostDTO objects.
    }

    public List<JobPostDTO> getByJobTitle(String title) {
        return jobPostRepository.findByJobTitle(title)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<JobPostDTO> getByJobType(JobType jobType) {
        return jobPostRepository.findByJobType(jobType)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<JobPostDTO> getByCompanyName(String companyName) {
        return jobPostRepository.findByCompanyName(companyName)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    
   

    private JobPostDTO mapToDTO(JobPost jobPost) {
        return new JobPostDTO(
            jobPost.getId(),
            jobPost.getJobTitle(),        //
            jobPost.getJobDescription(),  // 
            jobPost.getJobLocation(),
            jobPost.getCompanyName(),
            jobPost.getJobType(),
            jobPost.getPostedByEmail(),
            jobPost.getPostedDate()
        );
    }
    
    
}
