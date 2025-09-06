package com.hibernate.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hibernate.model.Employee;
import com.hibernate.model.Leave;
import com.hibernate.model.Manager;
import com.hibernate.repository.EmployeeRepository;
import com.hibernate.repository.LeaveRepository;
import com.hibernate.repository.ManagerRepository;


@Service
public class LeaveServicelmpl implements LeaveService{
	@Autowired
	private EmployeeRepository  employeeRepository;
	@Autowired
	private LeaveRepository leaveRepository;
	@Autowired
	private ManagerRepository managerRepository;

	@Override
	public Leave applyLeaveByEmployee(Leave leave, Long empid) {
		Employee emp = employeeRepository.findById(empid).orElse(null);
		if (emp !=null) {
			leave.setEmployee(emp);
			leave.setStatus("Panding");
			return leaveRepository.save(leave);
		}
		return null;
	}

	@Override
	public List<Leave> viewLeavesByEmployee(Long empid) {
		return leaveRepository.findByEmployeeId(empid);
	}

	@Override
	public List<Leave> viewAllPendingLeaves() {
		return leaveRepository.findByStatus("Pending");
	}

	@Override
	public Leave applyLeaveByManager(Leave leave, long managerid) {
		Manager manager = managerRepository.findById(managerid).orElse(null);
		if (manager !=null) {
			leave.setManager(manager);
			leave.setStatus("Panding");
			return leaveRepository.save(leave);
		}
		return null;
	}
	
	@Override
	public List<Leave>  viewLeavesByManager(Long managerid){
		return leaveRepository.findByManagerId(managerid);
	}

	@Override
	public String updateLeaveStatus(int leaveid, String status) {
		Leave leave = leaveRepository.findById(leaveid).orElse(null);
		if (leave !=null) {
			leave.setStatus(status.toUpperCase());
			return "Leave status updated to:" + status;
		}
		return "Leave ID not founs";
	}

}
