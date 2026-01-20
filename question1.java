import java.util.*;

interface Department {
    void assignDepartment(String deptname);
    String getDepartmentDetails();
}

abstract class Employee implements Department {
    private int employee_id;
    private String name;
    protected double base_salary;
    private String department;

    // Constructor
    public Employee(int employee_id, String name, double base_salary, String department) {
        this.employee_id = employee_id;
        this.name = name;
        this.base_salary = base_salary;
        this.department = department;
    }

    // Abstract method
    public abstract double calculateSalary();

    // Display details
    public void displayDetails() {
        System.out.println("ID: " + employee_id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + calculateSalary());
    }

    // Interface methods
    public void assignDepartment(String deptname) {
        this.department = deptname;
    }

    public String getDepartmentDetails() {
        return department;
    }

    // Getters & Setters
    public int getEmployeeID() {
        return employee_id;
    }

    public void setEmployeeID(int id) {
        this.employee_id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSalary() {
        return base_salary;
    }

    public void setBaseSalary(double salary) {
        this.base_salary = salary;
    }
}

class FullTimeEmployee extends Employee {
    public FullTimeEmployee(int id, String name, double fixedSalary, String department) {
        super(id, name, fixedSalary, department);
    }

    public double calculateSalary() {
        return base_salary;
    }
}

public class question1 {
    public static void main(String[] args) {
        Employee emp = new FullTimeEmployee(101, "Alice", 50000, "IT");
        emp.assignDepartment("hr");
        emp.displayDetails();
    }
}
