package com.hibernate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmployeeManagApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeManagApplication.class, args);
		System.out.println("Employee Managment System");
	}

}
