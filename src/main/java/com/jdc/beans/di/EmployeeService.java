package com.jdc.beans.di;

public class EmployeeService {
	
	private EmployeeDao dao;

	public EmployeeService(EmployeeDao dao) {
		super();
		this.dao = dao;
		System.out.println("Constructor called");
		System.out.println(dao);
	}
	
	public void setEmployeeDao(EmployeeDao dao) {
		this.dao = dao;
		System.out.println("Setter called");
		System.out.println(dao);
	}
	
	public void create(Employee e) {
		dao.insert(e);
		System.out.println("Create Method");
		System.out.println(dao);
	}

}
