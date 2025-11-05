package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.factory.ConnectionFactory;
import com.codegnan.model.Employee;

public class EmployeeDaoImpl implements EmployeeDao {

	public String save(Employee employee) {
		String status = "failure";
		String sql = "insert into emp1 values(?,?,?,?)";

		if (findBy(employee.getEno()) == null) {
			try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
				ps.setInt(1, employee.getEno());
				ps.setString(2, employee.getName());
				ps.setDouble(3, employee.getEsal());
				ps.setString(4, employee.getAddr());

				if (ps.executeUpdate() == 1) {
					status = "success";
				} else {
					status = "exist";
				}
			} catch (SQLException | ClassNotFoundException e) {
				e.printStackTrace();
			}
		}
		return status;
	}

	@Override
	public Employee findBy(int eno) {
		Employee employee = null;
		String sql = "select * from emp1 where eno=?";
		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, eno);

			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				employee = new Employee();
				employee.setEno(rs.getInt("eno"));
				employee.setName(rs.getString("name"));
				employee.setEsal(rs.getDouble("esal"));
				employee.setAddr(rs.getString("addr"));
			}
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		return employee;
	}

	public List<Employee> findAll() {
		List<Employee> employees = new ArrayList<>();
		String sql = "select * from emp1";
		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Employee emp = new Employee();
				emp.setEno(rs.getInt("eno"));
				emp.setName(rs.getString("name"));
				emp.setEsal(rs.getDouble("esal"));
				emp.setAddr(rs.getString("addr"));
				employees.add(emp);

			}

		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}
		return employees;
	}

	@Override
	public String update(Employee employee) {
		String status = "failure";
		String sql = "update emp1 set name=?,esal=?,addr=? where eno=?";
		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, employee.getName());
			ps.setDouble(2, employee.getEsal());
			ps.setString(3, employee.getAddr());
			ps.setInt(4, employee.getEno());
			if (ps.executeUpdate() == 1) {
				status = "success";
			}
		} catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();
		}

		return status;

	}

	@Override
	public String delete(int eno) {
		String status = "failure";
		String sql = "delete from emp1 where eno=?";
		try (Connection con = ConnectionFactory.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, eno);
			if (ps.executeUpdate() == 1) {
				status = "success";
			}
		}

		catch (SQLException | ClassNotFoundException e) {
			e.printStackTrace();

		}
		return status;
	}
}