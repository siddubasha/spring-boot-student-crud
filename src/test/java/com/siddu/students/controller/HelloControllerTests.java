package com.siddu.students.controller;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@WebMvcTest(controllers = HelloController.class)
public class HelloControllerTests {

	
	@Autowired
	private MockMvc mockMvc;
	
	
	@Test
	public void testHello() throws Exception {
		
		
		MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get("/");
		
		MvcResult mvcResult = mockMvc.perform(request).andReturn();
		
		MockHttpServletResponse response = mvcResult.getResponse();
		
		Assertions.assertEquals(200, response.getStatus());
		
	}
	
	
	
}
