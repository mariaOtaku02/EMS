package com.hibernate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.hibernate.model.Employee;
import com.hibernate.model.Leave;
import com.hibernate.model.Work;
import com.hibernate.security.JWTUtilizer;
import com.hibernate.services.EmployeeService;
import com.hibernate.services.LeaveService;

@RequestMapping("/employee")
@RestController
@CrossOrigin("*")
public class EmployeeController {
	@Autowired
	private JWTUtilizer jwtService ;
	@Autowired
	private EmployeeService employeeService ;
	@Autowired
	private LeaveService leaveService ; 
	
	private boolean isAuthorized(String authHeader , String expectedrole) {
		try {
			String token = authHeader.substring(7);
			String role = jwtService.validateToken(token).get("role");
			
			return role.equals(expectedrole);
		} catch (Exception e) {
			return false;
		}
		
	}
	@PostMapping(value ="/addemployee" , consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<String> registerEmployee(
			@RequestParam String name,
			@RequestParam String gender ,
			@RequestParam int age ,
			@RequestParam String designation ,
			@RequestParam String departement ,
			@RequestParam double salary ,
			@RequestParam String username ,
			@RequestParam String email ,
			@RequestParam String conatct ,
			@RequestParam MultipartFile photo ){
		try {
			Employee emp = new Employee();
			emp.setName(name);
			emp.setGender(gender);
			emp.setAge(age);
			emp.setDesignation(designation);
			emp.setDepartement(departement);
			emp.setSalary(salary);
			emp.setUsername(username);
			emp.setEmail(email);
			emp.setContact(conatct);
			emp.setPhoto(photo.getBytes());
			return ResponseEntity.ok(employeeService.registerEmployee(emp));
		}catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error occured");
		}
	}
	@GetMapping("/.viewprofile")
	public ResponseEntity<Employee>viewEmpProfile(@RequestParam Long empid ,@RequestHeader("Authorization")String authHeader){
		if(!isAuthorized(authHeader, "EMPLOYEE")) {
			return ResponseEntity.status(403).body(null);
		}
		return ResponseEntity.ok(employeeService.findEmployeeById(empid));
	}
	
	@GetMapping("/viewworks")
	public ResponseEntity<List<Work>>viewAssignedWorks(@RequestParam Long empid ,@RequestHeader("Authorization")String authHeader ){
		if(!isAuthorized(authHeader, "EMPLOYEE")) {
			return ResponseEntity.status(403).body(null);
	}
		return ResponseEntity.ok(employeeService.viewAllAssignedWorks(empid));
}
	@PostMapping("/applyleave")
	public ResponseEntity <Leave> applyLeave (@RequestBody Leave leave , @RequestParam Long empid,@RequestHeader("Authorization")String authHeader){
		String token = authHeader.substring(7);
		if (!jwtService.validateToken(token).get("role").equals("Employee")) {
			return ResponseEntity.status(403).body(null);
			
		}
		Leave l = leaveService.applyLeaveByEmployee(leave, empid);
		return ResponseEntity.ok(l);
	}
	@GetMapping("/viewownleaves")
	public ResponseEntity <List<Leave>>viewAllOwnLeaves(@RequestParam Long empid , @RequestHeader("Authorization")String authHeader){
		String token = authHeader.substring(7);
		if (!jwtService.validateToken(token).get("role").equals("Employee")) {
			return ResponseEntity.status(403).body(null);
			
		}
		List<Leave> le = leaveService.viewLeavesByEmployee(empid);
		return ResponseEntity.ok(le);
	}
	
}
