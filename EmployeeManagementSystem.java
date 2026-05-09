class Employee {
    String name;
    int employeeId;
    double salary;

    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Employee Name : " + name);
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Salary        : " + salary);
    }

    double calculateSalary() {
        return salary;
    }
}

class FullTimeEmployee extends Employee {
    double bonus;

    FullTimeEmployee(String name, int employeeId, double salary, double bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }

    double calculateSalary() {
        return salary + bonus;
    }

    void showFullTimeEmployee() {
        displayDetails();
        System.out.println("Bonus         : " + bonus);
        System.out.println("Total Salary  : " + calculateSalary());
    }
}

class PartTimeEmployee extends Employee {
    int hoursWorked;
    double hourlyRate;

    PartTimeEmployee(String name, int employeeId, double salary,
                     int hoursWorked, double hourlyRate) {

        super(name, employeeId, salary);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    void showPartTimeEmployee() {
        displayDetails();
        System.out.println("Hours Worked  : " + hoursWorked);
        System.out.println("Hourly Rate   : " + hourlyRate);
        System.out.println("Total Pay     : " + calculateSalary());
    }
}

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        FullTimeEmployee emp1 =
                new FullTimeEmployee("Paul", 121, 42000, 8000);

        PartTimeEmployee emp2 =
                new PartTimeEmployee("Tanuj", 135, 0, 35, 450);

        System.out.println("----- Full Time Employee -----");
        emp1.showFullTimeEmployee();

        System.out.println();

        System.out.println("----- Part Time Employee -----");
        emp2.showPartTimeEmployee();
    }
}