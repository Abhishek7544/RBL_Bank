package com.slashcode.employeemngmt.service;
import java.util.List;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;


import com.slashcode.employeemngmt.dto.Employee;

@Service
public class EmployeeServiceImpl implements IEmployeeService{
	
	List<Employee> empList=new ArrayList<>(Arrays.asList(
			new Employee(1,"Abhishek","AML_Department"),
			new Employee(2,"Ashutosh","KYC_Department"),
			new Employee(3,"Aman ", "Audit_Department")));
	@Override
	public List<Employee> getAllEmployee(){
		return empList;
	}
	@Override
	public Employee getEmployeeById(int empId) {
		return empList.stream().filter(e -> e.getempId() == empId).findFirst().get();
	}
	@Override
	public void addEmployee(Employee employee) {
		// TODO Auto-generated method stub
		empList.add(employee);
	}
	@Override
	public void updateEmployee(Employee employee, int empId) {
		// TODO Auto-generated method stub
		for(int i=0;i<empList.size();i++) {
			Employee e=empList.get(i);
			if(e.getempId()==empId) {
				empList.set(i, employee);
				return;
			}
		}
		
	}
	@Override
	public void deleteEmployee(int empId) {
		// TODO Auto-generated method stub
		empList.removeIf(e -> e.getempId()==empId);
	}
}