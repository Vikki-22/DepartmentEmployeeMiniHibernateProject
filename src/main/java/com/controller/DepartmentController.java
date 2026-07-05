package com.controller;

import java.util.List;

import com.entity.Department;
import com.service.DepartmentService;

public class DepartmentController {
	
	DepartmentService dao=new DepartmentService();
	

	public void addDepartment(Department department) {
		dao.addDepartment(department);
	}

	public void updateDepartment(Department department) {
		dao.updateDepartment(department);
	}
	
	public void deleteDepartment(int id) {
		dao.deleteDepartment(id);
	}
	
	public Department getDepartmentbyId(int id) {
		return dao.getDepartmentbyId(id);
	}
	
	public List<Department> viewAllDepartment(){
		return dao.viewAllDepartment();
	}
	
	public Long countDepartment() {
		return dao.countDepartment();
	}


}
