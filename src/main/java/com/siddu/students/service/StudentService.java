package com.siddu.students.service;

import java.util.List;

import com.siddu.students.entity.Student;

public interface StudentService {

	
	
	public Student addStudent(Student student);
	public Student getStudent(Long id);
	public List<Student> getAllStudents();
	public Student updateStudent(Student student);
	public String deleteStudent(Long id);
	
}
