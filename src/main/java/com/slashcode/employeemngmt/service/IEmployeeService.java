package com.slashcode.employeemngmt.service;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;

import com.slashcode.employeemngmt.dto.Employee;

public interface IEmployeeService {

	List<Employee> getAllEmployee();
	Employee getEmployeeById(int empId);
	void addEmployee(Employee employee);
	void updateEmployee(Employee employee , int empId);
	void deleteEmployee( int empId);
}
