package com.srikar.studentsys.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.srikar.studentsys.entity.Student;
import com.srikar.studentsys.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	public StudentService studentservice;
	
	public StudentController(StudentService studentservice) {
		this.studentservice=studentservice;
	}
	
	@PostMapping
	public Student createstudent(@RequestBody Student student) {
		return studentservice.saveStudent(student);
	}
	
	@GetMapping
	public List<Student> getAllStudent(){
		return studentservice.getallstudents();
	}
	
	@GetMapping("/{id}")
	public Student getstudentbyid(@PathVariable Long id) {
		return studentservice.getstudentbyid(id);
	}
	
	@PutMapping("/{id}")
	public Student eupdatestudent(@PathVariable Long id,
									@RequestBody Student student) {
		return studentservice.updatestudent(id, student);
	}
	
	@DeleteMapping("/{id}")
	public String deletestudent(@PathVariable Long id) {
		studentservice.deleteStudent(id);
		return "Student deleted successfully";
		
	}
	

}
