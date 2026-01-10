package com.siddu.students.service.impl;

import static org.hamcrest.CoreMatchers.anything;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.siddu.students.entity.Student;
import com.siddu.students.repository.StudentRepository;

@SpringBootTest
public class StudentServiceImplTests {

	@MockitoBean
	private StudentRepository studentRepository;
	
	@Autowired
	private StudentServiceImpl studentServiceImpl;
	
	
	@Test
	public void testGetStudent() {
		
		
		Student student= new Student(2L, "Siddu", "siddu@gmail.com", "8989567412");
		
		
		when(studentRepository.findById(Mockito.anyLong())).thenReturn(Optional.of(student));
		
		Student existedStudent = studentServiceImpl.getStudent(1L);
		
		Assertions.assertNotNull(existedStudent);
		
	}
	
	@Test
	public void testGetAllStudents() {
		
		
		Student student1= new Student(2L, "Siddu", "siddu@gmail.com", "8989567412");
		
		Student student2= new Student(3L, "Basha", "basha@gmail.com", "7845129632");
		
		
		when(studentRepository.findAll()).thenReturn(List.of(student1,student2));
		
		
		List<Student> students = studentServiceImpl.getAllStudents();
		
		Assertions.assertNotNull(students);
		
	}
	
	@Test
	public void testAddStudent() {
		Student student1= new Student(2L, "Siddu", "siddu@gmail.com", "8989567412");
		
		when(studentRepository.save(student1)).thenReturn(student1);
		
		Student savedStudent = studentServiceImpl.addStudent(student1);
		
		Assertions.assertNotNull(savedStudent);
	}
	
	
	@Test
	public void testUpdateStudent() {
		Student student1= new Student(2L, "Siddu", "siddu@gmail.com", "8989567412");
		Student updatedStudent= new Student(2L, "Siddu", "siddu.basha@gmail.com", "8989567412");
		
		when(studentRepository.findById(Mockito.anyLong())).thenReturn(Optional.of(student1));
		
		when(studentRepository.save(student1)).thenReturn(updatedStudent);
		
		
		Student actualStudent = studentServiceImpl.updateStudent(student1);
		
		Assertions.assertEquals(updatedStudent, actualStudent);
		
	}
	
	
	@Test
	public void testDeleteStudent() {
		
		studentRepository.deleteById(Mockito.anyLong());
		
		String actualMessage = studentServiceImpl.deleteStudent(Mockito.anyLong());
		
		Assertions.assertEquals("Student deleted successfully", actualMessage);
	}
	
	
}
