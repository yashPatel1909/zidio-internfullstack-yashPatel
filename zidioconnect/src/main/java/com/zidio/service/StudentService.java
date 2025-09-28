package com.zidio.service;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.zidio.dto.StudentDTO;
import com.zidio.entity.Student;
import com.zidio.entity.User;
import com.zidio.repository.StudentRepository;
import com.zidio.repository.UserRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private UserRepository userRepository;


    
    
//mapDTO() ensures that you're returning clean, controlled, and secure data 
//    to the frontend — not the full database entity. 
//    Using a DTO helps hide sensitive or internal fields (e.g., passwords, database IDs, timestamps).

// From entity (full DB model)
//    Student {
//      id, name, email, phone, qualification, resumeURL, createdAt, updatedAt
//    }
//
//    // To DTO (limited & clean for client)
//    StudentDTO {
//      id, name, email, phone, qualification, resumeURL
//    }

   
    public StudentDTO createOrUpdateStudent(StudentDTO dto) {
        // Fetch the User (assuming you pass userId in dto)
        User user = userRepository.findById(dto.id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + dto.id));

        // Create student and set user
        Student student = new Student(
                dto.id,
                dto.name,
                dto.email,
                dto.phone,
                dto.qualification,
                dto.resumeURL
        );
        student.setUser(user);

        Student savedStudent = studentRepository.save(student);
        return mapDTO(savedStudent);
    }


//    We use mapDTO(...) to convert a database entity (Student) into a data transfer object (StudentDTO)
    
    
    public StudentDTO getStudentByEmail(String email) {
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Student email not found"));
        return mapDTO(student);
    }

    public StudentDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student ID not found"));
        return mapDTO(student);
    }

    private StudentDTO mapDTO(Student student) {
        return new StudentDTO(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getPhone(),
                student.getQualification(),
                student.getResumeURL());
        
    }

	
}
