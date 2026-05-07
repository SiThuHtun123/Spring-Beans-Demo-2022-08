package com.jdc.test;

import java.util.Arrays;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.context.support.GenericXmlApplicationContext;

import com.jdc.beans.di.ArrayHolder;
import com.jdc.beans.di.ListHolder;
import com.jdc.beans.di.MapHolder;
import com.jdc.beans.di.SetHolder;
import com.jdc.beans.di.ValueHolder;

public class ValueHolderTest {
	
	@Test
	void test() {
		try(var context = new GenericXmlApplicationContext()) {
			context.load("classpath:value-injection.xml");
			context.refresh();
			var holder = context.getBean(ValueHolder.class);
			Assertions.assertNotNull(holder);
			
			var arrayHolder = context.getBean(ArrayHolder.class);
			var subjects = Arrays.toString(arrayHolder.getSubjects());
			System.out.println(subjects);
			
			var setHolder = context.getBean(SetHolder.class);
			System.out.println(setHolder.getNumbers());
			
			var listHolder = context.getBean(ListHolder.class);
			System.out.println(listHolder.getWeekEnds());
			
			var mapHolder = context.getBean(MapHolder.class);
			System.out.println(mapHolder.getDates());
		}
	}

}
