package com.hibernate.services;

import java.util.List;

import com.hibernate.model.Manager;

public interface ManagerService {
	public Manager checkmanagerlogin(String username , String password);
	public Manager findManagerById(Long id );
	public Manager findManagerByUsername(String username);
	public Manager findManagerByEmail(String email);
	public List <Manager> viewAlManagers();
	public List <Manager>viewAllEmployees();
	public String updateEmployeeAccountStatus(Long employeeid , String status);
	
	public String generateResetToken(String email);
	public boolean validationResetToken(String token);
	public boolean changePassword(Manager manager , String oldPassword , String newPassword );
	public void deleteResetToken(String token);
	public boolean isTokenExpired(String token);
	public void updatePassword(String token , String newPassword);
	

}
