package com.codegnan.dao;

import java.util.List;

import com.codegnan.model.Employee;

public interface EmployeeDao {
	public String save(Employee employee);

	public Employee findBy(int eno);

	public List<Employee> findAll();

	public String update(Employee employee);

	public String delete(int eno);
}
