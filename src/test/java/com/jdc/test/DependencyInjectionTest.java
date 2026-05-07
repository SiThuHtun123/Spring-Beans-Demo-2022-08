package com.jdc.test;

import org.junit.jupiter.api.Test;
import org.springframework.context.support.GenericXmlApplicationContext;

import com.jdc.beans.di.Employee;
import com.jdc.beans.di.EmployeeService;

public class DependencyInjectionTest {
	
	@Test
	void test_di_with_constructor() {
		try(var context = new GenericXmlApplicationContext("classpath:di-demo.xml")) {
			var service = context.getBean(EmployeeService.class);
			
			var e = new Employee();
			e.setName("Aung Aung");
			e.setEmail("aung@gmail.com");
			service.create(e);
		}
	}

}
