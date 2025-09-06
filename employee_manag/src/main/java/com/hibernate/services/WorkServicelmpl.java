package com.hibernate.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hibernate.model.Admin;
import com.hibernate.model.Employee;
import com.hibernate.model.Manager;
import com.hibernate.model.Work;
import com.hibernate.repository.AdminRepository;
import com.hibernate.repository.EmployeeRepository;
import com.hibernate.repository.ManagerRepository;
import com.hibernate.repository.WorkRepository;

@Service
public class WorkServiceImpl implements WorkService {

    @Autowired 
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private AdminRepository adminRepository;
    
    @Autowired
    private WorkRepository workRepository;
    
    @Autowired
    private ManagerRepository managerRepository;

    @Override
    public Work assignWorkByAdminToEmployee(Work work, Long empid, Long adminid) {
        Employee emp = employeeRepository.findById(empid).orElse(null);
        Admin admin = adminRepository.findById(adminid).orElse(null);
        if (emp != null && admin != null) {
            work.setEmployee(emp);
            work.setAssignedByAdmin(admin);
            return workRepository.save(work);
        }
        return null;
    }

    @Override
    public Work assignWorkByAdminToManager(Work work, Long managerid, Long adminid) {
        Manager manager = managerRepository.findById(managerid).orElse(null);
        Admin admin = adminRepository.findById(adminid).orElse(null);
        if (manager != null && admin != null) {
            work.setManager(manager);
            work.setAssignedByAdmin(admin);
            return workRepository.save(work);
        }
        return null;
    }

    @Override
    public Work assignWorkByManagerToEmployee(Work work, Long empid, Long managerid) {
        Employee emp = employeeRepository.findById(empid).orElse(null);
        Manager manager = managerRepository.findById(managerid).orElse(null);
        if (emp != null && manager != null) {
            work.setEmployee(emp);
            work.setAssignedByManager(manager);
            return workRepository.save(work);
        }
        return null;
    }

    @Override
    public List<Work> viewAllWorksofEmployee(Long eid) {
        return workRepository.findByEmployeeId(eid);
    }

    @Override
    public List<Work> viewWorksAssignedByManager(Long managerid) {
        return workRepository.findByAssignedByManager(managerid);
    }

    @Override
    public List<Work> viewWorksAssignedByAdmin(Long adminid) {
        return workRepository.findByAssignedByAdmin(adminid);
    }
}
