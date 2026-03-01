package com.srikar.studentsys.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.srikar.studentsys.entity.Student;
import com.srikar.studentsys.repository.StudentRepository;

@Service
public class StudentService {
	
	private StudentRepository studentRepository;// object created 
	
	public StudentService(StudentRepository studentRepository) {// passing the object to constructor
		this.studentRepository=studentRepository; // assigns the object to the variable 
	}
	
	public Student saveStudent(Student student) {
		return studentRepository.save(student);
	}
	
	public List<Student> getallstudents(){
		return studentRepository.findAll();
	}
	
	public Student getstudentbyid(Long id) {
		return studentRepository.findById(id)
				.orElseThrow(()-> new RuntimeException("Student not found"));
	}
	
	public Student updatestudent(Long id, Student student) {
		Student existingStudent= studentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Student not found"));
		
		existingStudent.setName(student.getName());
		existingStudent.setEmail(student.getEmail());
		existingStudent.setMobileNumber(student.getMobileNumber());
		existingStudent.setRollNumber(student.getRollNumber());
		existingStudent.setBranch(student.getBranch());
		
		return studentRepository.save(existingStudent);
	}
	
	public void deleteStudent(Long id) {
		studentRepository.deleteById(id);
	}
}
