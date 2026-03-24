package com.AIML3B.Rest_Api.Services;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.AIML3B.Rest_Api.model.Student;
import com.AIML3B.Rest_Api.Repository.StudentRepository;


@Service
public class StudentServices {

    @Autowired
    private StudentRepository repository;

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public Student getStudentById(int id) {
        return repository.getById(id);
    }
}