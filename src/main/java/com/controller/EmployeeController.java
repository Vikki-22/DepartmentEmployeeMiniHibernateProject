package com.controller;

import java.util.List;

import com.entity.Employee;
import com.service.EmployeeService;

public class EmployeeController {
	
	EmployeeService dao=new EmployeeService();
	

	public void addEmployee(Employee employee) {
		dao.addEmployee(employee);
	}
	
	public void updateEmployee(Employee employee) {
		dao.updateEmployee(employee);
	}
	
	public void deleteEmployee(int id) {
		dao.deleteEmployee(id);
	}
	
	public Employee getEmployeebyId(int id) {
		return dao.getEmployeebyId(id);
	}
	
	public List<Employee> viewAllEmployee(){
		return dao.viewAllEmployee();
	}
	
	public List<Employee> searchEmployeeByDeptId(int id){
		return dao.searchEmployeeByDeptId(id);
	}
	
	public Long countEmployee() {
		return dao.countEmployee();
	}



}
