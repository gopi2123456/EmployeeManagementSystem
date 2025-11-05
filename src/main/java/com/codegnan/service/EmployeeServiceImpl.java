package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.EmployeeDao;
import com.codegnan.dao.EmployeeDaoImpl;
import com.codegnan.model.Employee;

public class EmployeeServiceImpl implements EmployeeService{
EmployeeDao dao=new EmployeeDaoImpl();
	
	public String addEmployee(Employee employee) {
		
		return dao.save(employee);
	}


	public Employee getEmployeeByEno(int eno) {

		return dao.findBy(eno);
	}


	public List<Employee> getAllEmployees() {
		
		return dao.findAll();
	}

	
	public String updateEmployee(Employee employee) {
		
		return dao.update(employee);
	}


	public String deleteEmployee(int eno) {
		
		return dao.delete(eno);
	}

}
