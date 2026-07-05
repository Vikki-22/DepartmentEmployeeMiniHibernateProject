import java.util.List;
import java.util.Scanner;

import com.controller.DepartmentController;
import com.controller.EmployeeController;
import com.entity.Department;
import com.entity.Employee;

public class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		DepartmentController Dcontroller=new DepartmentController();
		EmployeeController   Econtroller=new EmployeeController();
		
		 while (true) {

	            System.out.println("\n===== Employee Department MANAGEMENT SYSTEM =====");
	            System.out.println("1.  Add Department");
	            System.out.println("2.  Update Department");
	            System.out.println("3.  Delete Department");
	            System.out.println("4.  View Department");
	            System.out.println("5.  Get Department by Id");
	            System.out.println("6.  Count Department");
	            System.out.println("7.  Add Employee");
	            System.out.println("8.  Update Employee");
	            System.out.println("9.  Delete Employee");
	            System.out.println("10. View Employee");
	            System.out.println("11. Get Employee by Id");
	            System.out.println("12. Get Employee by Department Id");
	            System.out.println("13. Count Employee");
	            System.out.println("14. Exit");

	            System.out.print("Enter Choice : ");
	            int ch = sc.nextInt();

	            switch (ch) {

	            case 1:
	                System.out.print("Enter Department Id : ");
	                int did = sc.nextInt();
	                sc.nextLine();
	                System.out.print("Enter Department Name : ");
	                String dname = sc.nextLine();
	                System.out.print("Enter Department Location  : ");
	                String dlocation = sc.nextLine();
                    Department department=new Department(did, dname, dlocation, null);
	                Dcontroller.addDepartment(department);
	                System.out.println("Department added successfully...");
	                break;
	                
	            case 2:
	            	    System.out.print("Enter Department Id : ");
		                did = sc.nextInt();
		                sc.nextLine();
		                System.out.print("Enter Department Name : ");
		                dname = sc.nextLine();
		                System.out.print("Enter Department Location  : ");
		                dlocation = sc.nextLine();
	                    Department department1=new Department(did, dname, dlocation, null);
		                Dcontroller.updateDepartment(department1);
		                System.out.println("Department updated successfully...");
		                break;
		                
	            case 3:
	            	System.out.print("Enter Department Id : ");
	                did = sc.nextInt();
	                sc.nextLine();
	            	Dcontroller.deleteDepartment(did);
	            	break;
	            	
	            case 4:
	            	List<Department> ls=Dcontroller.viewAllDepartment();
	            	for(Department d:ls) {
	            		System.out.println(d);
	            	}
	            	break;
	            
	            case 5:
	            	System.out.print("Enter Department Id : ");
	                did = sc.nextInt();
	            	Department department2=Dcontroller.getDepartmentbyId(did);
	            	System.out.println(department2);
	            	break;
	            case 6:
	                System.out.println("Total Department = " + Dcontroller.countDepartment());
	                break;
                     
		        case 7:
		        	  System.out.print("Enter Employee Id : ");
		              int eid = sc.nextInt();
		              sc.nextLine();
		              System.out.print("Enter Employee Name : ");
		              String ename = sc.nextLine();
		              System.out.print("Enter Employee Salary : ");
		              int esalary = sc.nextInt();
		              sc.nextLine();
		              System.out.print("Enter Employee Designation : ");
		              String designation = sc.nextLine();
		              System.out.print("Enter Employee Department ID : ");
		              int depid = sc.nextInt();
		              sc.nextLine();
		              Department dd = new Department();
		              dd.setId(depid);
		              Employee e = new Employee();
		              e.setId(eid);
		              e.setName(ename);
		              e.setSalary(esalary);
		              e.setDesignation(designation);
		              e.setDepartment(dd);
		              Econtroller.addEmployee(e);
		              System.out.println("Employee added successfully...");
		              break;
		              
		        case 8:
		        	  System.out.print("Enter Employee Id : ");
		               eid = sc.nextInt();
		              sc.nextLine();
		              System.out.print("Enter Employee Name : ");
		               ename = sc.nextLine();
		              System.out.print("Enter Employee Salary : ");
		               esalary = sc.nextInt();
		              sc.nextLine();
		              System.out.print("Enter Employee Designation : ");
		              designation = sc.nextLine();
		              System.out.print("Enter Employee Department ID : ");
		              depid = sc.nextInt();
		              sc.nextLine();
		              Department dd1 = new Department();
		              dd1.setId(depid);
		              Employee e1 = new Employee();
		              e1.setId(eid);
		              e1.setName(ename);
		              e1.setSalary(esalary);
		              e1.setDesignation(designation);
		              e1.setDepartment(dd1);
		              Econtroller.updateEmployee(e1);
		              System.out.println("Employee updated successfully...");
		              break;
		              
		        case 9:
		        	 System.out.print("Enter Employee Id : ");
		             eid = sc.nextInt();
		             sc.nextLine();
		             Econtroller.deleteEmployee(eid);
		             break;
		             
		        case 10:
		        	List<Employee> l=Econtroller.viewAllEmployee();
		        	for(Employee val:l) {
		        		System.out.println(val);
		        	}
		        	break;
		        
		        case 11:
		        	System.out.print("Enter Employee Id : ");
		            eid = sc.nextInt();
		            sc.nextLine();
		            Employee emp=Econtroller.getEmployeebyId(eid);
		            System.out.println(emp);
		            break;
		            
		        case 12:
		        	System.out.println("Enter Department Id for get All Employee");
		        	depid = sc.nextInt();
		            sc.nextLine();
		           List<Employee> empp=Econtroller.searchEmployeeByDeptId(depid);
		           for(Employee val:empp) {
		        	   System.out.println(val);
		           }
		           break;
		             
		        case 13:
		            System.out.println("Total Employee = " + Econtroller.countEmployee());
		            break;
	               

               case 14:
                   System.out.println("Thank You...");
                   System.exit(0);
           	
           	
              default:
           	       System.out.println("Invalid Choice");
           }
       }
	}

}
