package com.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Department {
@Id
private int id;
private String name;
private String location;
@OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
private List<Employee> employees;
public Department() {
	super();
	// TODO Auto-generated constructor stub
}
public Department(int id, String name, String location, List<Employee> employees) {
	super();
	this.id = id;
	this.name = name;
	this.location = location;
	this.employees = employees;
}
public Department(String name, String location, List<Employee> employees) {
	super();
	this.name = name;
	this.location = location;
	this.employees = employees;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getLocation() {
	return location;
}
public void setLocation(String location) {
	this.location = location;
}
public List<Employee> getEmployees() {
	return employees;
}
public void setEmployees(List<Employee> employees) {
	this.employees = employees;
}
@Override
public String toString() {
    return "Department [id=" + id +
            ", name=" + name +
            ", location=" + location +
            "]";
}


}
