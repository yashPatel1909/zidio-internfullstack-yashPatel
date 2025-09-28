package com.zidio.dto;

public class AnalysticsResponse {
	
	public Long totalUsers;
	public Long totalStudents;
	public Long totalRecruiters;
	public Long totalJobPosts;
	public Long totalApplications;
	public Long totalAuth;
    public Long totalAdmins;
	public Long totalFileUpload;
	public Long totalEmails;
	public Long subscriptionplan;
	public Long payment;
	public Long userSubScriptionStatus;
	
	
	public AnalysticsResponse() {}


	public AnalysticsResponse(Long totalStudents, Long totalRecruiters, Long totalJobPosts, Long totalApplications,
			Long totalAuth, Long totalAdmins, Long totalFileUpload, Long totalEmails, Long subscriptionplan,
			Long payment, Long userSubScriptionStatus) {
		super();
		this.totalStudents = totalStudents;
		this.totalRecruiters = totalRecruiters;
		this.totalJobPosts = totalJobPosts;
		this.totalApplications = totalApplications;
		this.totalAuth = totalAuth;
		this.totalAdmins = totalAdmins;
		this.totalFileUpload = totalFileUpload;
		this.totalEmails = totalEmails;
		this.subscriptionplan = subscriptionplan;
		this.payment = payment;
		this.userSubScriptionStatus = userSubScriptionStatus;
	}
	
	
	
	  public AnalysticsResponse(Long totalUsers,Long totalStudents,
              Long totalRecruiters,
              Long totalJobPosts,
              Long totalApplications,
              Long totalAdmins,
              Long subscriptionplan,
              Long payment,
              Long userSubScriptionStatus) {
						this.totalUsers = totalUsers;
						this.totalStudents = totalStudents;
						this.totalRecruiters = totalRecruiters;
						this.totalJobPosts = totalJobPosts;
						this.totalApplications = totalApplications;
						this.totalAdmins = totalAdmins;
						this.subscriptionplan = subscriptionplan;
						this.payment = payment;
						this.userSubScriptionStatus = userSubScriptionStatus;
						}
	
}


