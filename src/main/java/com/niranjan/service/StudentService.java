package com.niranjan.service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import com.niranjan.DTOs.StudentDTO;
import com.niranjan.customExceptions.NoStudentExistException;
import com.niranjan.entities.Student;
import com.niranjan.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;
	
	public Student addStudent(StudentDTO studentDTO) {
		Student student = new Student();
		student.setName(studentDTO.getName());
		student.setMarks(studentDTO.getMarks());
		return studentRepository.save(student);
	}
	
	public Student getStudentById(Long id) {
		return studentRepository.findById(id).orElseThrow(()-> new NoStudentExistException("Student is not found with id : "+ id));
	}
	
	public List<Student> getAllStudents(){
		return studentRepository.findAll();
	}
	
	public Student updateStudentPUT(Long id,StudentDTO studentDTO) {
		Student studentExist = studentRepository.findById(id).orElseThrow(()-> new NoStudentExistException("Student is not found with id : "+ id ));
	    studentExist.setName(studentDTO.getName());
	    studentExist.setMarks(studentDTO.getMarks());
	    return studentRepository.save(studentExist);
	}
	
	public Student updateStudentPatch(Long id, Map<String , Object> fields) {
		Student studentExist = studentRepository.findById(id).orElseThrow(()-> new NoStudentExistException("Student is not found with id : "+ id ));
	    fields.forEach((key,value)->{
	    	Field field = ReflectionUtils.findField(Student.class, key);
	    	field.setAccessible(true);
	    	ReflectionUtils.setField(field, studentExist, value);
	    });
	    return studentRepository.save(studentExist);
	}
	
	public void deleteStudent(Long id) {
		Student studentExist = studentRepository.findById(id).orElseThrow(()-> new NoStudentExistException("Student is not found with id : "+ id ));
		studentRepository.deleteById(studentExist.getId());
	}
	
}
