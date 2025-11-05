package com.codegnan.model;

public class Employee {
	private int eno;
	private String name;
	private double esal;
	private String addr;
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee(int eno, String name, double esal, String addr) {
		super();
		this.eno = eno;
		this.name = name;
		this.esal = esal;
		this.addr = addr;
	}
	public int getEno() {
		return eno;
	}
	public void setEno(int eno) {
		this.eno = eno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getEsal() {
		return esal;
	}
	public void setEsal(double esal) {
		this.esal = esal;
	}
	public String getAddr() {
		return addr;
	}
	public void setAddr(String addr) {
		this.addr = addr;
	}
	@Override
	public String toString() {
		return "Employee [eno=" + eno + ", name=" + name + ", esal=" + esal + ", addr=" + addr + "]";
	}
	
	
}
