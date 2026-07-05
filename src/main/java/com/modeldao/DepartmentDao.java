package com.modeldao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.Dbutil.HibernateUtil;
import com.entity.Department;

public class DepartmentDao {
	// Add Department
	public void addDepartment(Department department) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		session.persist(department);
		tx.commit();
		session.close();
	}
	
	// Update Department
	public void updateDepartment(Department department) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		session.merge(department);
		tx.commit();
		session.close();
	}
	
	// get department by ID
	public Department getDepartmentbyId(int id){
		 Session session=HibernateUtil.getSessionFactory().openSession();
		 Department department=session.get(Department.class, id);
		 session.close();
		return department;
	}
	
	// delete department by id
	public void deleteDepartment(int id) {
		
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		 Department department=session.get(Department.class, id);
		   if (department != null) {
		        session.remove(department);
		    }
		    tx.commit();
		 session.close();
	}
	
	//view All department
	public List<Department> viewAllDepartment(){
		Session session=HibernateUtil.getSessionFactory().openSession();
		List<Department> ls=session.createQuery("from Department",Department.class).list();
		session.close();
		return ls;
	}
	
	//count Department
	public Long countDepartment() {
		
		Session session=HibernateUtil.getSessionFactory().openSession();
		Long count = session
		        .createQuery("select count(*) from Department", Long.class)
		        .getSingleResult();
		session.close();
		return count;
	}

}
