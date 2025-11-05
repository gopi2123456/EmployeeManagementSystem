package com.codegnan.service;

import java.util.List;

import com.codegnan.model.Employee;

public interface EmployeeService {
	public String addEmployee(Employee employee);

	public Employee getEmployeeByEno(int eno);

	public List<Employee> getAllEmployees();

	public String updateEmployee(Employee employee);

	public String deleteEmployee(int eno);

}
