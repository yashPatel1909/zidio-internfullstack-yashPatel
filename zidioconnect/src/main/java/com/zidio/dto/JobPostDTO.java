package com.zidio.dto;

import java.util.Date;

import com.zidio.Enum.JobType;

public class JobPostDTO {

	public Long id;
	public String jobTitle;
	public String jobDescription;
	public String jobLocation;
	public String companyName;
	public JobType jobType;
	public String postedByEmail;
	public Date postedDate;

    public JobPostDTO() {}

    public JobPostDTO(Long id, String jobTitle, String jobDescription, String jobLocation,
                      String companyName, JobType jobType, String postedByEmail, Date postedDate) {
        this.id = id;
        this.jobTitle = jobTitle;
        this.jobDescription = jobDescription;
        this.jobLocation = jobLocation;
        this.companyName = companyName;
        this.jobType = jobType;
        this.postedByEmail = postedByEmail;
        this.postedDate = postedDate;
    }

	
	
	
}
