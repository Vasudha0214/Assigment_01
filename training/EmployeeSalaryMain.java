package training;

abstract class EmployeeBase {

    abstract void calculateSalary();

    void employeeDetails() {
        System.out.println("Employee Details");
    }
}

class FullTimeEmployee extends EmployeeBase {

    void calculateSalary() {
        System.out.println("Full Time Salary = 50000");
    }
}

class PartTimeEmployee extends EmployeeBase {

    void calculateSalary() {
        System.out.println("Part Time Salary = 20000");
    }
}

public class EmployeeSalaryMain {

    public static void main(String[] args) {

        FullTimeEmployee f = new FullTimeEmployee();
        f.employeeDetails();
        f.calculateSalary();

        PartTimeEmployee p = new PartTimeEmployee();
        p.employeeDetails();
        p.calculateSalary();
    }
}