package com.hibernate.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hibernate.model.Admin;
import com.hibernate.model.Employee;
import com.hibernate.model.Leave;
import com.hibernate.model.Manager;
import com.hibernate.model.Work;
import com.hibernate.security.JWTUtilizer;
import com.hibernate.services.AdminService;
import com.hibernate.services.ManagerService;
import com.hibernate.services.WorkService;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {
	@Autowired
	private ManagerService managerService;
	@Autowired
	private WorkService workService ;

	@Autowired
	private AdminService adminService;
	@Autowired
	private JWTUtilizer jwtService ;

 @PostMapping("/addmanager")
 public ResponseEntity<String>addManager(@RequestBody Manager manager , @RequestHeader("Authorization") String authHeader){
	 String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body("Access denied! Admin privileges required");
	 }
	 adminService.addManager(manager);
	 return ResponseEntity.ok("Manager added successfully with ID "+ manager.getId());
 }
 @GetMapping("/viewallmanagers")
 public ResponseEntity <List<Manager>>viewAllManagers(@RequestHeader("Authorization")String authHeader){
	 String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body(null);
	 }
	 return ResponseEntity.ok(adminService.viewAllManagers());
 }
 @GetMapping("/viewallemployee")
 public ResponseEntity <List<Employee>>viewAllEmployees(@RequestHeader("Authorization")String authHeader){
	 String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body(null);
	 }
	 return ResponseEntity.ok(adminService.viewAllEmployees());
 
 }
 

 @PutMapping("/assignedworktomanager")
 public ResponseEntity<String>assignWorkToManager(@RequestBody Work work, @RequestParam String assignedRole , String authHeader){
	 String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body(null); 
		 }
	 Manager m = new Manager();
	 Admin a = new Admin();
	 workService.assignWorkByAdminToManager(work,m.getId(), a.getId());
	 return ResponseEntity.ok("work assigned to manager successfuly");	 
 }
 
 @PutMapping("/assignedworktoemployee")
 public ResponseEntity<String>assignWorkToEmployee(@RequestBody Work work, @RequestParam String assignedRole , String authHeader){
	 String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body(null); 
		 }
	 Employee e = new Employee();
	 Admin a = new Admin();
	 workService.assignWorkByAdminToManager(work,e.getId(), a.getId());
	 return ResponseEntity.ok("work assigned to employee successfuly");	 
 }
 
 
 @PutMapping("/updateEMPaccstatus")
 public ResponseEntity<String>updateEmployeeAccountStatus(@RequestParam Long empid , @RequestHeader("Authorization") String authHeader ){
	 String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body(null);
	 }
	 String status = "ACCEPTED";
	 String message = managerService.updateEmployeeAccountStatus(empid, status.toUpperCase());
	 return ResponseEntity.ok(message);
 }
 
 
 @GetMapping("/viewallapplications")
 public ResponseEntity <List<Leave>>viewAllLeaveApplications(@RequestHeader("Authorization")String authHeader){
	 String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body(null);
	 }
 
	 List <Leave> leaves = adminService.viewAllLeaveApplications();
	 return ResponseEntity.ok(leaves);
 }
 
@DeleteMapping("/deletemanager")
public ResponseEntity<String>deleteManager(@RequestParam Long mid ,@RequestHeader("Authorization")String authHeader){
	String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body("access denied ! Admin privileges required");
	 }
	 
	 String res = adminService.deleteManager(mid);
	 return ResponseEntity.ok(res);
}
@DeleteMapping("/deleteemployee")
public ResponseEntity<String>deleteEmployee(@RequestParam Long eid ,@RequestHeader("Authorization")String authHeader){
	String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body("access denied ! Admin privileges required");
	 }
	 
	 String res = adminService.deleteEmployee(eid);
	 return ResponseEntity.ok(res);
}

@GetMapping("/viewemployeeworks")
public ResponseEntity<List<Work>>viewEmployeeAssignedWorks(@RequestParam Long eid ,@RequestHeader("Authorization")String authHeader){
	String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body(null);
	 }
	 List<Work> works = workService.viewAllWorksofEmployee(eid);
	 return ResponseEntity.ok(works);
}
@GetMapping("/viewassignedworksbymanager")
public ResponseEntity <List<Work>> getWorksAssignedByManager(@RequestParam Long mid ,@RequestHeader("Authorization")String authHeader){
	String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body(null);
	 }
	 List<Work> works=workService.viewWorksAssignedByManager(mid);
	 return ResponseEntity.ok(works);
}


@GetMapping("/viewassignedworksbyadmin")
public ResponseEntity <List<Work>> getWorksAssignedByAdmin(@RequestParam Long id ,@RequestHeader("Authorization")String authHeader){
	String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body(null);
	 }
	 List<Work> works=workService.viewWorksAssignedByAdmin(id);
	 return ResponseEntity.ok(works);
}
@GetMapping("/managercount")
public ResponseEntity <Long> getManagerCount(@RequestHeader("Authorization")String authHeader){
	String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body(null);
	 }
	 return ResponseEntity.ok(adminService.managercount());
	 
}
@GetMapping("/employeecount")
public ResponseEntity <Long> getEmployeeCount(@RequestHeader("Authorization")String authHeader){
	String token = authHeader.substring(7);
	 if (!jwtService.validateToken(token).get("role").equals("ADMIN")) {
		 return ResponseEntity.status(403).body(null);
	 }
	 return ResponseEntity.ok(adminService.employeecount());
}

}

