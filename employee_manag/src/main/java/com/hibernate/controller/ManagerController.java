package com.hibernate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hibernate.model.Employee;
import com.hibernate.model.Leave;
import com.hibernate.model.Manager;
import com.hibernate.model.Work;
import com.hibernate.security.JWTUtilizer;
import com.hibernate.services.EmployeeService;
import com.hibernate.services.LeaveService;
import com.hibernate.services.ManagerService;
import com.hibernate.services.WorkService;

@RestController
@RequestMapping("/manager")
@CrossOrigin("*")
public class ManagerController {
	
	@Autowired 
	private JWTUtilizer jwtService ;
	@Autowired
	private ManagerService managerService;
	@Autowired
	private EmployeeService employeeService ;
	@Autowired
	private LeaveService leaveService ;
	@Autowired
	private WorkService workService;
	 
	private boolean isAuthorized(String authHeader , String expectedrole) {
		try {
			String token = authHeader.substring(7);
			String role = jwtService.validateToken(token).get("role");
			
			return role.equals(expectedrole);
		} catch (Exception e) {
			return false;
		}
		
	}
	
	@GetMapping("/viewallemployees")
	public ResponseEntity<List<Manager>> viewAllEmployees(@RequestHeader("Authorization")String authHeader){
		if(!isAuthorized(authHeader , "Manager")) {
			return ResponseEntity.status(403).body(null);
		}
		
		 return ResponseEntity.ok(managerService.viewAllEmployees());
	}
	@PutMapping("/updateempaccstatus")
	public ResponseEntity <String> updateEmpAccountStatus(@RequestParam Long empid , @RequestParam String status, @RequestHeader("Authorization")String authHeader){
		String token = authHeader.substring(7);
		if (!jwtService.validateToken(token).get("role").equals("MANAGER")) {
			return ResponseEntity.status(403).body("Access Denied ! manager privileges required");
			
		}
		String message = managerService.updateEmployeeAccountStatus(empid, status.toUpperCase());
		return ResponseEntity.ok(message); 
	}
	
	@PostMapping("/applyleave")
	public ResponseEntity <Leave> applyLeave (@RequestBody Leave leave , @RequestParam Long managerid,@RequestHeader("Authorization")String authHeader){
		String token = authHeader.substring(7);
		if (!jwtService.validateToken(token).get("role").equals("MANAGER")) {
			return ResponseEntity.status(403).body(null);
			
		}
		Leave l = leaveService.applyLeaveByManager(leave, managerid);
		return ResponseEntity.ok(l);
	}
	@GetMapping("/viewownleaves")
	public ResponseEntity <List<Leave>>viewAllOwnLeaves(@RequestParam Long managerid , @RequestHeader("Authorization")String authHeader){
		String token = authHeader.substring(7);
		if (!jwtService.validateToken(token).get("role").equals("MANAGER")) {
			return ResponseEntity.status(403).body(null);
			
		}
		List<Leave> le = leaveService.viewLeavesByManager(managerid);
		return ResponseEntity.ok(le);
	}
	@PutMapping("/updateleavesstatus")
	public ResponseEntity<String>updateEmployeeLeaveStatus(@RequestHeader("Authorization")String authHeader ,@RequestParam int leaveid ,@RequestParam String status){
		String token = authHeader.substring(7);
		if (!jwtService.validateToken(token).get("role").equals("MANAGER")) {
			return ResponseEntity.status(403).body("Access Denied ! manager privileges required");
			
		}
		String result = leaveService.updateLeaveStatus(leaveid, status);
		return ResponseEntity.ok(result);
	}
	@PostMapping("/assignworktoemp")
	public ResponseEntity<String>assignWorkToEmployee(@RequestBody Work work , @RequestParam Long managerid , @RequestParam Long empid , @RequestHeader("Authorization")String authHeader ){
		String token = authHeader.substring(7);
		if (!jwtService.validateToken(token).get("role").equals("MANAGER")) {
			return ResponseEntity.status(403).body("Access Denied ! manager privileges required");
			
		}
		workService.assignWorkByManagerToEmployee(work, empid, managerid);
		return ResponseEntity.ok("Work assigned to employee successfully");
	}
	public ResponseEntity <List<Work>>viewAssignedWorks( @RequestParam Long managerid , @RequestParam Long empid , @RequestHeader("Authorization")String authHeader){
		String token = authHeader.substring(7);
		if (!jwtService.validateToken(token).get("role").equals("MANAGER")) {
			return ResponseEntity.status(403).body(null);
			
		}
		List<Work> le =workService.viewWorksAssignedByManager(managerid);
		return ResponseEntity.ok(le);
	}

}
