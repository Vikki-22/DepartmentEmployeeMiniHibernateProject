 Employee Department Management System

A Java console-based application developed using **Hibernate ORM**, **JPA**, **MySQL**, and **Maven**. This project demonstrates **One-to-Many** and **Many-to-One** relationships between `Department` and `Employee` entities while performing complete CRUD operations.

 🚀 Features

- Add Department
- Update Department
- Delete Department
- View All Departments
- Get Department by ID
- Count Departments
- Add Employee
- Update Employee
- Delete Employee
- View All Employees
- Get Employee by ID
- Search Employees by Department ID
- Count Employees
- Hibernate HQL Queries
- One-to-Many & Many-to-One Mapping

 🛠️ Technologies Used

- Java 21
- Hibernate ORM 6
- Jakarta Persistence (JPA)
- MySQL
- Maven
- Eclipse IDE

 📂 Project Structure


src
│
├── entity
│   ├── Department.java
│   └── Employee.java
│
├── dao
│   ├── DepartmentDAO.java
│   └── EmployeeDAO.java
│
├── controller
│   ├── DepartmentController.java
│   └── EmployeeController.java
│
├── util
│   └── HibernateUtil.java
│
└── Main.java


 🗄️ Database Schema

  Department

| Field | Type |
|-------|------|
| id | int |
| name | varchar |
| location | varchar |

  Employee

| Field | Type |
|-------|------|
| id | int |
| name | varchar |
| designation | varchar |
| salary | int |
| department_id | int (Foreign Key) |

 🔗 Entity Relationship


Department (1)
      |
      | OneToMany
      |
Employee (ManyToOne)


 ▶️ How to Run

1. Clone the repository.
2. Create a MySQL database.
3. Update database credentials in `hibernate.cfg.xml`.
4. Run the project using Maven.
5. Execute `Main.java`.

 📸 Output

Console-based menu-driven Employee Department Management System with CRUD operations.

## 👨‍💻 Author

**Vikki Chandrawanshi**
