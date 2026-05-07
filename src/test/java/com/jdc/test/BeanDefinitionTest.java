package com.jdc.test;

import org.junit.jupiter.api.Test;
import org.springframework.context.support.GenericXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

public class BeanDefinitionTest {
	
	@Test
	void test_create_ioc_container() {
		try(var context = new GenericXmlApplicationContext()) {
			var config = new ClassPathResource("application.xml");
			context.load(config);
			context.refresh();
			System.out.println(context.getBeanDefinitionCount());
		}
	}

}
