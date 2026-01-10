package com.siddu.students.controller;

import static org.hamcrest.CoreMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.bean.override.mockito.MockReset;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.assertj.MockMvcTester.MockMvcRequestBuilder;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.siddu.students.entity.Student;
import com.siddu.students.service.StudentService;

import tools.jackson.databind.ObjectMapper;

@WebMvcTest(controllers = StudentController.class)
public class StudentControllerTests {

	
	
	@Autowired
	private MockMvc mockMvc;
	
	
	@MockitoBean
	private StudentService studentService;
	
	
	@Test
	public void testGetStudent() throws Exception {
		
		Student student= new Student(2L, "Siddu", "siddu@gmail.com", "8989567412");
		
		when(studentService.getStudent(Mockito.anyLong())).thenReturn(student);
		
		MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get("/api/students/{id}",2L);
		
		MvcResult mvcResult = mockMvc.perform(request).andReturn();
		
		MockHttpServletResponse response = mvcResult.getResponse();
		
		Assertions.assertEquals(200, response.getStatus());
		
	}
	
	@Test
	public void testGetStudents() throws Exception {
		
		Student student1= new Student(2L, "Siddu", "siddu@gmail.com", "8989567412");
		
		Student student2= new Student(3L, "Siddu", "siddu@gmail.com", "8989567412");
		
		
		when(studentService.getAllStudents()).thenReturn(List.of(student1,student2));
		
		
		MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get("/api/students");
		
		MvcResult mvcResult = mockMvc.perform(request).andReturn();
		
		MockHttpServletResponse response = mvcResult.getResponse();
		
		Assertions.assertEquals(200, response.getStatus());
		
	}
	
	
	
	@Test
	public void testAddStudent() throws Exception {
		
		Student student1= new Student(2L, "Siddu", "siddu@gmail.com", "8989567412");
		
		ObjectMapper mapper= new ObjectMapper();
		
		String studentAsString = mapper.writeValueAsString(student1);
		
		
		when(studentService.addStudent(student1)).thenReturn(student1);
		
		MockHttpServletRequestBuilder request = MockMvcRequestBuilders.post("/api/students/add")
				.contentType("application/json")
				.content(studentAsString);
		
		mockMvc.perform(request)
		.andExpect(status().isCreated());
		
	}
	
	@Test
	public void testUpdateStudent() throws Exception {
		
    Student student1= new Student(2L, "Siddu", "siddu@gmail.com", "8989567412");
		
		ObjectMapper mapper= new ObjectMapper();
		
		String studentAsString = mapper.writeValueAsString(student1);
		
		when(studentService.updateStudent(student1)).thenReturn(student1);
		
		MockHttpServletRequestBuilder request = MockMvcRequestBuilders.put("/api/students/update/{id}",2L)
				.contentType("application/json")
				.content(studentAsString);
		
		  mockMvc.perform(request).andExpect(status().isOk());
	}
	
	
	@Test
	public void testDeleteStudent() throws Exception {
		
		
		when(studentService.deleteStudent(Mockito.anyLong())).thenReturn("Student deleted successfully");
		
		
		MockHttpServletRequestBuilder request = MockMvcRequestBuilders.delete("/api/students/{id}",2L);
		
		    MvcResult mvcResult = mockMvc.perform(request).andReturn();
		    
		    MockHttpServletResponse response = mvcResult.getResponse();
		    
		    String actual = response.getContentAsString();
		    
		    Assertions.assertEquals("Student deleted successfully", actual);
		    
	}
	
	
	
	
}
