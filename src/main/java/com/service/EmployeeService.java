package com.service;

import java.util.List;

import com.entity.Employee;
import com.modeldao.EmployeeDao;

public class EmployeeService {
	EmployeeDao dao=new EmployeeDao();
	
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
