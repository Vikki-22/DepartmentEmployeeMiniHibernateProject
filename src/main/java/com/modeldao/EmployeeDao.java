package com.modeldao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.Dbutil.HibernateUtil;
import com.entity.Employee;

public class EmployeeDao {
	
    // add Employee
	public void addEmployee(Employee employee) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx= session.beginTransaction();
		session.persist(employee);
		tx.commit();
		session.close();
	}
	
	// Update Employee
	public void updateEmployee(Employee employee) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx= session.beginTransaction();
		session.merge(employee);
		tx.commit();
		session.close();
	}
	
	//delete Employee
	public void deleteEmployee(int id) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		Employee employee=session.get(Employee.class, id);
		session.remove(employee);
		tx.commit();
		session.close();
	}
	
   //search employee by id 
	public Employee getEmployeebyId(int id) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Employee employee=session.get(Employee.class, id);
		session.close();
		return employee;
	}
	
	//view all Employee
	public List<Employee> viewAllEmployee(){
		Session session=HibernateUtil.getSessionFactory().openSession();
		List<Employee> ls=session.createQuery("from Employee",Employee.class).list();
		return ls;
	}
	
	//count Employee
	
	public Long countEmployee() {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Long count = session
		        .createQuery("select count(*) from Employee", Long.class)
		        .getSingleResult();
		session.close();
		return count;
	}
	
	// search emp by id
	public List<Employee> searchEmployeeByDeptId(int id) {
	    Session session = HibernateUtil.getSessionFactory().openSession();
	    List<Employee> list = session.createQuery(
	            "from Employee e where e.department.id = :id",
	            Employee.class)
	            .setParameter("id", id)
	            .list();

	    session.close();

	    return list;
	}
}
