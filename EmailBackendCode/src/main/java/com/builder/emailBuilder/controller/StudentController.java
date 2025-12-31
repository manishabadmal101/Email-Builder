package com.builder.emailBuilder.controller;

import com.builder.emailBuilder.dto.EmailTemplateDTO;
import com.builder.emailBuilder.dto.StudentDTO;
import com.builder.emailBuilder.entity.EmailTemplate;
import com.builder.emailBuilder.entity.Student;
import com.builder.emailBuilder.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/student")
@RestController
public class StudentController {

    @Autowired
    private StudentRepository repository;

    @PostMapping("/save")
    public ResponseEntity<?> saveStudent(@RequestBody StudentDTO dto){
        Student template=new Student();
        template.setFirstName(dto.getFirstName());
        template.setLastName(dto.getLastName());
        template.setEmailId(dto.getEmailId());
        template.setPhoneNumber(dto.getPhoneNumber());
        template.setFirstName(dto.getFirstName());
        template.setCustomerId(dto.getCustomerId());
        repository.save(template);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() ->
                new RuntimeException("Template not found")
        );
    }

    @GetMapping("/getAll")
    public List<Student> getAllStudent() {
        return repository.findAll();
    }
}
