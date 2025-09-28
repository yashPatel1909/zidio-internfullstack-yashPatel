package com.zidio.dto;

import java.util.Date;

import com.zidio.Enum.Status;

public class ApplicationDTO {

    public Long id;
    public Long studentId;
    public Long jobId;
    public String resumeURL;
    public Status status;
    public Date applicationDate;

    public ApplicationDTO() {
    }

    // Fixed constructor parameter order
    public ApplicationDTO(Long id, Long studentId, Long jobId, String resumeURL, Status status, Date applicationDate) {
        this.id = id;
        this.studentId = studentId;
        this.jobId = jobId;
        this.resumeURL = resumeURL;
        this.status = status;
        this.applicationDate = applicationDate;
    }
}
