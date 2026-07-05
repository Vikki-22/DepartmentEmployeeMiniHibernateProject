package com.service;

import java.util.List;

import com.entity.Department;
import com.modeldao.DepartmentDao;

public class DepartmentService {
	
	DepartmentDao depDao=new DepartmentDao();
	
	public void addDepartment(Department department) {
		depDao.addDepartment(department);
	}

	public void updateDepartment(Department department) {
		depDao.updateDepartment(department);
	}
	
	public void deleteDepartment(int id) {
		depDao.deleteDepartment(id);
	}
	
	public Department getDepartmentbyId(int id) {
		return depDao.getDepartmentbyId(id);
	}
	
	public List<Department> viewAllDepartment(){
		return depDao.viewAllDepartment();
	}
	
	public Long countDepartment() {
		return depDao.countDepartment();
	}
}
