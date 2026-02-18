package com.niranjan.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.niranjan.DTOs.StudentDTO;
import com.niranjan.customExceptions.NoStudentExistException;
import com.niranjan.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

	@Autowired
	private StudentService service;
	
	@PostMapping("/add")
	public ResponseEntity<?> addStudent(@RequestBody StudentDTO studentDTO){
		return ResponseEntity.status(HttpStatus.CREATED).body(service.addStudent(studentDTO));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getStudentById(@PathVariable Long id){
		return ResponseEntity.status(HttpStatus.OK).body(service.getStudentById(id));
	}
	
	@GetMapping("/all")
	public ResponseEntity<?> getAllStudents(){
		return ResponseEntity.status(HttpStatus.CREATED).body(service.getAllStudents());
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> updateByPUT(@PathVariable Long id,@RequestBody StudentDTO studentDTO){
		return ResponseEntity.status(HttpStatus.OK).body(service.updateStudentPUT(id, studentDTO));
	}
	
	@PatchMapping("/{id}")
	public ResponseEntity<?> updateByPATCH(@PathVariable Long id,@RequestBody Map<String, Object> fields){
		return ResponseEntity.status(HttpStatus.OK).body(service.updateStudentPatch(id, fields));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteStudent(@PathVariable Long id){
		service.deleteStudent(id);
		return ResponseEntity.status(HttpStatus.OK).body("Student deleted with id :" + id);
	}
	
}
