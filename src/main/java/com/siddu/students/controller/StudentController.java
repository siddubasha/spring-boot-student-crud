package com.siddu.students.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.siddu.students.entity.Student;
import com.siddu.students.service.StudentService;

@Controller
@ResponseBody
@RequestMapping("/api/students")
public class StudentController {

	
	@Autowired
	private StudentService studentService;
	
	@PostMapping("/add")
	@ResponseStatus(value = HttpStatus.CREATED)
	public Student addStudent(@RequestBody Student student) {
		
		return studentService.addStudent(student);
	}
	
	@GetMapping("/{id}")
	public Student getStudent(@PathVariable Long id) {
		return studentService.getStudent(id);
	}
	
	@GetMapping
	public List<Student> getStudents() {
		return studentService.getAllStudents();
	}
	
	@PutMapping("/update/{id}")
	public Student updateStudent(@PathVariable Long id,@RequestBody Student student) {
		student.setId(id);
		return studentService.updateStudent(student);
	}
	
	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable Long id) {
		return studentService.deleteStudent(id);
	}
	
	
	
	
}
