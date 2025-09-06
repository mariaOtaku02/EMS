package com.hibernate.services;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hibernate.model.Admin;
import com.hibernate.model.Email;
import com.hibernate.model.Employee;
import com.hibernate.model.Leave;
import com.hibernate.model.Manager;
import com.hibernate.repository.AdminRepository;
import com.hibernate.repository.EmailRepository;
import com.hibernate.repository.EmployeeRepository;
import com.hibernate.repository.LeaveRepository;
import com.hibernate.repository.ManagerRepository;

@Service
public class AdminServicelmpl implements AdminService{
	
	
	@Autowired
	private AdminRepository adminRepository ;
	@Autowired
	private ManagerRepository managerRepository ;
	@Autowired
	private EmployeeRepository employeeRepository;
	@Autowired
	private EmailRepository emailRepository;
	@Autowired
	private LeaveRepository leaveRepository ;
	@Autowired
	
	private EmailService emailService ;
	

	@Override
	public Admin checkadminlogin(String username, String password) {
		return adminRepository.findByUsernameAndPasword(username, password);
		
	}

	@Override
	public Manager addManager(Manager manager) {
		Long manager_id = generateRandomManagerId();
		String randomPassword=generateRandomPassword(8);
		
		manager.setId(manager_id);
		manager.setPassword(randomPassword);
		Manager savedManager = managerRepository.save(manager);
		
		Email e = new Email();
		e.setReciepent(manager.getEmail());
		e.setSubject("Welcome Manager to EMS !");
		e.setMessage("hello"+manager.getName()+
				"\n\n You have been successfully admitted .\n\n Manager ID"+manager.getId()
				+"here is your username"+manager.getName()+
				"\nPassword : "+manager.getPassword());
		emailRepository.save(e);
		
		emailService.sendEmail(e.getReciepent(),e.getSubject(),e.getMessage() );
		
		return savedManager;
	}

	@Override
	public List<Manager> viewAllManagers() {
		return managerRepository.findAll();
	}

	@Override
	public String deleteManager(Long eid) {
		Optional <Manager>manager =managerRepository.findById(eid);
		if(manager.isPresent()) {
			managerRepository.deleteById(eid);
			return"Manager deleted successfully";
		}
		else {
			return "Manager ID not found";
		}
	}

	@Override
	public List<Employee> viewAllEmployees() {
		return employeeRepository.findAll();
	}
	
	@Override
	public String deleteEmployee(Long mid) {
		Optional <Employee>employee =employeeRepository.findById(mid);
		if(employee.isPresent()) {
			employeeRepository.deleteById(mid);
			return"Employee deleted successfully";
		}
		else {
			return "Employee ID not found";
		}
	}

	@Override
	public long managercount() {
		return managerRepository.count();
	}

	@Override
	public long employeecount() {
		return employeeRepository.count();
	}


	@Override
	public List<Leave> viewAllLeaveApplications() {
		return leaveRepository.findAll();
		
	}
	private long generateRandomManagerId() {
		Random random = new Random();
		return 1000 + random.nextInt(9000);
	}
	private String generateRandomPassword(int length) {
		String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"  ;
		String lower ="abcdefghijklmnopqrstuvwxyz";
		String digits ="123456789";
		String special = "?!@#$*";
		String combined = upper + lower +digits +special ;
		StringBuilder sb= new StringBuilder ();
		Random random =new Random ();
		
		sb.append(upper.charAt(random.nextInt(upper.length())));
		sb.append(lower.charAt(random.nextInt(lower.length())));
		sb.append(digits.charAt(random.nextInt(digits.length())));
		sb.append(special.charAt(random.nextInt(special.length())));
		
		
		for(int i =4 ; i<length ; i++) {
			sb.append(combined.charAt(random.nextInt(combined.length())));
		}
		return sb.toString();
		 
	}

}
