package ua.example;

import ua.example.db.DBConfig;
import ua.example.db.DBConnection;
import ua.example.dao.DepartmentDAO;
import ua.example.dao.EmployeeDAO;
import ua.example.dao.TaskDAO;
import ua.example.model.Department;
import ua.example.model.Employee;
import ua.example.model.Task;

import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        DBConfig cfg = new DBConfig();
        DBConnection db = new DBConnection(cfg);
        DepartmentDAO departmentDAO = new DepartmentDAO(db);
        EmployeeDAO employeeDAO = new EmployeeDAO(db);
        TaskDAO taskDAO = new TaskDAO(db);

        try {
            System.out.println("=== Departments ===");
            List<Department> deps = departmentDAO.findAll();
            deps.forEach(System.out::println);

            System.out.println("\n=== All employees ===");
            List<Employee> employees = employeeDAO.findAll();
            employees.forEach(System.out::println);

            System.out.println("\n=== All tasks ===");
            List<Task> tasks = taskDAO.findAll();
            tasks.forEach(System.out::println);

            System.out.println("\n=== Employees in department IT (id=2) ===");
            List<Employee> itEmployees = employeeDAO.findByDepartment(2);
            itEmployees.forEach(System.out::println);

            System.out.println("\n=== Add task for employee id=1 ===");
            int newTaskId = taskDAO.addTask("New integration task", 1);
            System.out.println("Created task id = " + newTaskId);

            System.out.println("\n=== Tasks for employee id=1 ===");
            List<Task> tasksFor1 = taskDAO.findByEmployee(1);
            tasksFor1.forEach(System.out::println);

            System.out.println("\n=== Delete employee id=3 (and cascade delete their tasks) ===");
            boolean deleted = employeeDAO.deleteEmployee(3);
            System.out.println("Deleted employee id=3: " + deleted);

            System.out.println("\n=== Employees after deletion ===");
            employeeDAO.findAll().forEach(System.out::println);

            System.out.println("\n=== Tasks after deletion (tasks of employee 3 should be removed) ===");
            taskDAO.findAll().forEach(System.out::println);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
