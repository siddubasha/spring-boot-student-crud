package com.siddu.students.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.siddu.students.entity.Student;
import com.siddu.students.repository.StudentRepository;
import com.siddu.students.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService{
	
	@Autowired
	private StudentRepository studentRepository;

	@Override
	public Student addStudent(Student student) {
		
		return studentRepository.save(student);
	}

	@Override
	public Student getStudent(Long id) {
		
		return studentRepository.findById(id).get();
	}

	@Override
	public List<Student> getAllStudents() {
		
		return studentRepository.findAll();
	}

	@Override
	public Student updateStudent(Student student) {
		
		
      Student existingStudent = studentRepository.findById(student.getId()).get();
      
      
      existingStudent.setName(student.getName());
      existingStudent.setEmail(student.getEmail());
      existingStudent.setMobile(student.getMobile());
      
	  return studentRepository.save(existingStudent);
	}

	@Override
	public String deleteStudent(Long id) {
		
		studentRepository.deleteById(id);
		
		return "Student deleted successfully";
	}

}
