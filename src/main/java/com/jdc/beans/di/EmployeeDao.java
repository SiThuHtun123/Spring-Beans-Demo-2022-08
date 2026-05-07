package com.jdc.beans.di;

public class EmployeeDao {
	
	public void insert(Employee e) {
		System.out.println("""
				Employee name is %s,
				Employee email is %s
				""".formatted(e.getName(), e.getEmail()));
	}

}
