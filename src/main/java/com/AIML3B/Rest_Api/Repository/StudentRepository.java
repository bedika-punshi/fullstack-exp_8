package com.AIML3B.Rest_Api.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.AIML3B.Rest_Api.model.Student;


public interface StudentRepository extends JpaRepository<Student, Integer> {

}