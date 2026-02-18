package com.niranjan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.niranjan.entities.Student;

public interface StudentRepository extends JpaRepository<Student,Long> {

}
