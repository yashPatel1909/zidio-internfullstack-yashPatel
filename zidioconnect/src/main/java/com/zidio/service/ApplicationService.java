package com.zidio.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio.Enum.Status;
import com.zidio.dto.ApplicationDTO;
import com.zidio.entity.Application;
import com.zidio.repository.ApplicationRepository;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    public ApplicationDTO apply(ApplicationDTO dto) {
        Application app = new Application();
        app.setId(dto.id);
        app.setStudentId(dto.studentId);
        app.setJobId(dto.jobId);
        app.setResumeURL(dto.resumeURL);
        app.setStatus(dto.status);
        app.setApplicationDate(dto.applicationDate);

        Application saved = applicationRepository.save(app);
        return new ApplicationDTO(
            saved.getId(),
            saved.getStudentId(),
            saved.getJobId(),
            saved.getResumeURL(),
            saved.getStatus(),
            saved.getApplicationDate()
        );
    }

    public List<ApplicationDTO> getApplicationByStudentId(Long studentId) {
        return applicationRepository.findByStudentId(studentId)
            .stream()
            .map(app -> new ApplicationDTO(
                app.getId(),
                app.getStudentId(),
                app.getJobId(),
                app.getResumeURL(),
                app.getStatus(),
                app.getApplicationDate()
            ))
            .collect(Collectors.toList());
    }

    public List<ApplicationDTO> getApplicationByJobId(Long jobId) {
        return applicationRepository.findByJobId(jobId)
            .stream()
            .map(app -> new ApplicationDTO(
                app.getId(),
                app.getStudentId(),
                app.getJobId(),
                app.getResumeURL(),
                app.getStatus(),
                app.getApplicationDate()
            ))
            .collect(Collectors.toList());
    }

    public void updateStatus(Long id, Status status) {
        Application app = applicationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Application not found"));
        app.setStatus(status);
        applicationRepository.save(app);
    }
}
