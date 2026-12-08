abstract class Employee {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateSalary();

    public abstract String getType();
}

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }

    @Override
    public String getType() {
        return "Full-Time";
    }
}

class PartTimeEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, double hoursWorked, double hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    @Override
    public String getType() {
        return "Part-Time";
    }
}

public class Payroll {
    public static void main(String[] args) {

        Employee[] employees = {
                new FullTimeEmployee("Nimali", 150000),
                new PartTimeEmployee("Kamala", 80, 1200),
                new FullTimeEmployee("Sunil", 120000)
        };

        for (Employee employee : employees) {
            System.out.println(
                    employee.getName()
                            + " | " + employee.getType()
                            + " | Salary: " + employee.calculateSalary()
            );
        }
    }
}