package com.slashcode.employeemngmt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.Serializable;

@SpringBootApplication
public class EmployeeManagementAPI implements Serializable {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagementAPI.class ,args);
	}
}
