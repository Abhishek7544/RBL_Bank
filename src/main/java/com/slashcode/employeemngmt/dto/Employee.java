package com.slashcode.employeemngmt.dto;

public class Employee {
	private int empId;
	private String empName;
	private String deptName;
	
	public Employee(int empId , String empName , String deptName){
		super();
		this.empId=empId;
		this.empName=empName;
		this.deptName=deptName;
	}
	public Employee (){
		super();
	}

	
	public void setempId(int empId) {
		this.empId=empId;
	}
	public int getempId() {
		return empId;
	}
	
	public void setempName(String empName) {
		this.empName=empName;
	}
	public String getempName() {
		return empName;
	}
	
	public void setdeptName(String deptName) {
		this.deptName=deptName;
	}
	public String getdeptName() {
		return deptName;
	}	
}
