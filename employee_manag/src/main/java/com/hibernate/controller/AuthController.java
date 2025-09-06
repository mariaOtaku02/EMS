package com.hibernate.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hibernate.dto.LoginRequest;
import com.hibernate.model.Employee;
import com.hibernate.model.Admin;
import com.hibernate.model.Manager;
import com.hibernate.security.JWTUtilizer;
import com.hibernate.services.AdminService;
import com.hibernate.services.EmployeeService;
import com.hibernate.services.ManagerService;

@RestController
@RequestMapping("/auth/checkapi")
@CrossOrigin("*")
public class AuthController {
	@Autowired
	private AdminService adminService;
	@Autowired
	private ManagerService managerService ;
	@Autowired 
	private EmployeeService employeeService;
	@Autowired
	private JWTUtilizer jwtService ;
	
	@GetMapping("/")
	public String home() {
		return "Employee management system backend project is running";
	}
	@PostMapping("/checklogin")
	public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
	    String identifier = loginRequest.getIdentifier();
	    String password = loginRequest.getPassword();

	    Admin admin = adminService.checkadminlogin(identifier, password);
	    Manager manager = managerService.checkmanagerlogin(identifier, password);
	    Employee employee = employeeService.checkemplogin(identifier, password);

	    if (admin != null) {
	        String token = jwtService.generateJWTToken(admin.getUsername(), "ADMIN");
	        Map<String, Object> res = new HashMap<>();
	        res.put("role", "admin");
	        res.put("message", "Login successful");
	        res.put("token", token);
	        res.put("data", admin);
	        return ResponseEntity.ok(res);
	        }

	    if (manager != null) {
	        String token = jwtService.generateJWTToken(manager.getUsername(), "MANAGER");
	        Map<String, Object> res = new HashMap<>();
	        res.put("role", "manager");
	        res.put("message", "Login successful");
	        res.put("token", token);
	        res.put("data", manager);
	        return ResponseEntity.ok(res);
	    }

	    if (employee != null) {
	        if (employee.getAccountstatus().equalsIgnoreCase("accepted")) {
	            String token = jwtService.generateJWTToken(employee.getUsername(), "EMPLOYEE");
	            Map<String, Object> res = new HashMap<>();
	            res.put("role", "employee");
	            res.put("message", "Login successful");
	            res.put("token", token);
	            res.put("data", employee);
	            return ResponseEntity.ok(res);
	        } else {
	            return ResponseEntity.status(401).body(
	                Map.of("message",
	                       "Account not approved yet, please contact administration. Status: " + employee.getAccountstatus())
	            );
	        }
	    }

	    return ResponseEntity.status(401).body(
	        Map.of("message", "Invalid username / email or password")
	    );
	}

	
}
