package com.hibernate.services;

import java.util.List;

import com.hibernate.model.Leave;

public interface LeaveService {
	public Leave applyLeaveByEmployee(Leave leave ,Long empid);
	public List<Leave> viewLeavesByEmployee(Long empid);
	public List<Leave> viewAllPendingLeaves();
	public Leave applyLeaveByManager(Leave leave , long managerid);
	public String updateLeaveStatus(int leaveid , String status);
	List<Leave> viewLeavesByManager(Long managerid);
	

}
