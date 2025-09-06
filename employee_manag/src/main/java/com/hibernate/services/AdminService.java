package com.hibernate.services;

import java.util.List;

import com.hibernate.model.Admin;
import com.hibernate.model.Manager;
import com.hibernate.model.Employee;
import com.hibernate.model.Leave;

public interface AdminService {
	
	
	public Admin checkadminlogin (String username , String password);
	
	public Manager addManager(Manager manager);
	public List<Manager> viewAllManagers();
	public String deleteManager(Long mid);
	public List <Employee> viewAllEmployees ();
	public String deleteEmployee(Long eid);
	public long managercount();
	public long employeecount();
	//public String assignedutyToManager(Work work , Long managerid);
	//public String assignedutyToEmployee(Work work , int employeeid);
	public List <Leave>  viewAllLeaveApplications();
	}
