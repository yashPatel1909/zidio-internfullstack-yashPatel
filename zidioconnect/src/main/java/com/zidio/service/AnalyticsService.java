package com.zidio.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.zidio.dto.AnalysticsResponse;
import com.zidio.repository.AdminUserRepository;
import com.zidio.repository.ApplicationRepository;
import com.zidio.repository.JobPostRepository;
import com.zidio.repository.PaymentRepository;
import com.zidio.repository.RecruiterRepository;
import com.zidio.repository.StudentRepository;
import com.zidio.repository.SubscriptionPlanRepository;
import com.zidio.repository.UserPaymentStatusRepository;
import com.zidio.repository.UserRepository;

@Service
public class AnalyticsService {
	    @Autowired
	    private RestTemplate restTemplate;
	    
	    @Autowired
	    private UserRepository userRepository;
	    
	    @Autowired
	    private StudentRepository studentRepository;
	    
	    @Autowired
	    private RecruiterRepository recruiterRepository;
	    
	    @Autowired
	    private JobPostRepository jobPostRepository;
	    
	    @Autowired
	    private ApplicationRepository applicationRepository;
	    
	    @Autowired
	    private AdminUserRepository authRepository;
	    
	    @Autowired
	    private SubscriptionPlanRepository subscriptionPlanRepository;
	    
	    @Autowired
	    private PaymentRepository paymentRepository;
	    
	    @Autowired
	    private UserPaymentStatusRepository userPaymentStatusRepository;
         
	
	public AnalysticsResponse collectData() {
		Long students= restTemplate.getForObject("http://student-service/internal/count", Long.class);
		Long recruiters= restTemplate.getForObject("http://recruiter-service/internal/count", Long.class);
		Long jobPosts= restTemplate.getForObject("http://jobpost-service/internal/count", Long.class);
		Long applications = restTemplate.getForObject("http://application-service/internal/count", Long.class);
		Long auth=restTemplate.getForObject("http://auth-service/internal/count", Long.class);
		Long admins=restTemplate.getForObject("http://admin-service/internal/count", Long.class);
		Long email=restTemplate.getForObject("http://email-service/internal/count", Long.class);
		Long fileUpload=restTemplate.getForObject("http://fileUpload-service/internal/count", Long.class);
		
		Long subscriptionplan = restTemplate.getForObject("http://subscriptionplan-service/internal/count", Long.class);
	    Long payment = restTemplate.getForObject("http://payment-service/internal/count", Long.class);
	    Long userSubScriptionStatus = restTemplate.getForObject("http://usersubscriptionstatus-service/internal/count", Long.class);
		return new AnalysticsResponse(students,recruiters,jobPosts,applications,auth,admins,email,fileUpload,subscriptionplan,payment,userSubScriptionStatus);
		
		
//		The AnalyticsService is a centralized dashboard service that collects data from all other services
//		using RestTemplate:
//			This call sends a request to the student-service and gets the count of students.

		
//		q. Is it mandatory to define all services inside AnalyticsService?
//				 NO, it is not mandatory to define all services inside AnalyticsService
//	             You only include what is needed — not everything.

//		If you're building a dashboard to show total counts from multiple modules, 
//		you only define those services in AnalyticsService that contribute to those counts.

	}
	
	public AnalysticsResponse getSummary() {
        return new AnalysticsResponse(
        		userRepository.count(),
                studentRepository.count(),
                recruiterRepository.count(),
                jobPostRepository.count(),
                applicationRepository.count(),
                authRepository.count(),
                subscriptionPlanRepository.count(),
                paymentRepository.count(),
                userPaymentStatusRepository.count()
        );
    }
	
	
}
