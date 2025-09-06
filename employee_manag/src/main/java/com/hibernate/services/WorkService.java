package com.hibernate.services;

import java.util.List;

import com.hibernate.model.Work;

public interface WorkService {
	public Work assignWorkByAdminToEmployee(Work work , Long empid , int adminid);
	public Work assignWorkByAdminToManager(Work work,Long managerid , int adminid);
	
	public Work assignWorkByManagerToEmployee(Work work , Long empid , Long managerid);
	public List<Work> viewAllWorksofEmployee(Long eid);
	public List<Work> viewWorksAssignedByManager (Long managerid);
	public List<Work> viewWorksAssignedByAdmin(Long id);
	Work assignWorkByAdminToManager(Work work, Long managerid, Long adminid);
	Work assignWorkByAdminToEmployee(Work work, Long empid, Long adminid);
	

}
