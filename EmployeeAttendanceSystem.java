import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

// Abstract base class
abstract class Employee {
    private String empId;
    private String name;
    private int daysPresent;

    public Employee(String empId, String name, int daysPresent) {
        this.empId = empId;
        this.name = name;
        this.daysPresent = daysPresent;
    }

    public String getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }

    public int getDaysPresent() {
        return daysPresent;
    }

    // Abstract method to be overridden by subclasses
    public abstract double calculateSalary();

    public void displayDetails() {
        System.out.println("ID: " + empId + " | Name: " + name + 
                           " | Days Present: " + daysPresent + 
                           " | Calculated Salary: ₹" + String.format("%.2f", calculateSalary()));
    }

    // Override equals and hashCode so HashSet checks uniqueness based on empId
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || !(o instanceof Employee)) return false;
        Employee employee = (Employee) o;
        return Objects.equals(empId, employee.empId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(empId);
    }
}

// Subclass 1: Permanent Employee (Fixed monthly salary prorated by attendance + bonus)
class PermanentEmployee extends Employee {
    private double monthlyBaseSalary;
    private double fixedAllowance;

    public PermanentEmployee(String empId, String name, int daysPresent, double monthlyBaseSalary, double fixedAllowance) {
        super(empId, name, daysPresent);
        this.monthlyBaseSalary = monthlyBaseSalary;
        this.fixedAllowance = fixedAllowance;
    }

    @Override
    public double calculateSalary() {
        // Assuming 30 working days in a month
        double dailyRate = monthlyBaseSalary / 30.0;
        return (dailyRate * getDaysPresent()) + fixedAllowance;
    }
}

// Subclass 2: Contract Employee (Paid strictly per day worked)
class ContractEmployee extends Employee {
    private double dailyWage;

    public ContractEmployee(String empId, String name, int daysPresent, double dailyWage) {
        super(empId, name, daysPresent);
        this.dailyWage = dailyWage;
    }

    @Override
    public double calculateSalary() {
        return dailyWage * getDaysPresent();
    }
}

// Main class to test the system
public class EmployeeAttendanceSystem {
    private Set<Employee> employeeSet = new HashSet<>();

    public void addEmployee(Employee emp) {
        if (employeeSet.add(emp)) {
            System.out.println("Added: " + emp.getName() + " (" + emp.getEmpId() + ")");
        } else {
            System.out.println("Duplicate Rejected: Employee ID " + emp.getEmpId() + " already exists!");
        }
    }

    public void generatePayrollReport() {
        System.out.println("\n--- Monthly Attendance & Payroll Report ---");
        for (Employee emp : employeeSet) {
            emp.displayDetails();
        }
    }

    public static void main(String[] args) {
        EmployeeAttendanceSystem system = new EmployeeAttendanceSystem();

        // Creating employees
        Employee emp1 = new PermanentEmployee("EMP101", "Arjun", 28, 60000, 5000);
        Employee emp2 = new ContractEmployee("EMP102", "Priya", 22, 1800);
        Employee emp3 = new PermanentEmployee("EMP103", "Karthik", 30, 75000, 7000);
        
        // Duplicate ID test
        Employee duplicateEmp = new ContractEmployee("EMP101", "Duplicate User", 15, 1500);

        // Adding to HashSet
        system.addEmployee(emp1);
        system.addEmployee(emp2);
        system.addEmployee(emp3);
        system.addEmployee(duplicateEmp); // Will be rejected

        // Display calculated salaries using overridden methods
        system.generatePayrollReport();
    }
}
