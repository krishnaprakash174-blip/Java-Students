import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private double salary;
    private String department;

    public Employee(int id, String name, double salary, String department) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return String.format("ID: %-5d | Name: %-15s | Department: %-12s | Salary: %.2f",
                id, name, department, salary);
    }
}
public class EmployeeSystem {
    private static ArrayList<Employee> employeeList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n=== Employee Management System ===");
            System.out.println("1. Add Employee");
            System.out.println("2. Remove Employee");
            System.out.println("3. Search Employee");
            System.out.println("4. Display All Employees");
            System.out.println("5. Sort Employees by Salary");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    removeEmployee();
                    break;
                case 3:
                    searchEmployee();
                    break;
                case 4:
                    displayAllEmployees();
                    break;
                case 5:
                    sortEmployeesBySalary();
                    break;
                case 6:
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 6.");
            }
        } while (choice != 6);
    }

    // 1. Add Employee
    private static void addEmployee() {
        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        // Prevent duplicate IDs
        for (Employee emp : employeeList) {
            if (emp.getId() == id) {
                System.out.println("Error: Employee with ID " + id + " already exists.");
                return;
            }
        }

        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        employeeList.add(new Employee(id, name, salary, department));
        System.out.println("Employee added successfully!");
    }

    // 2. Remove Employee by ID
    private static void removeEmployee() {
        System.out.print("Enter Employee ID to remove: ");
        int id = scanner.nextInt();

        boolean removed = employeeList.removeIf(emp -> emp.getId() == id);

        if (removed) {
            System.out.println("Employee removed successfully!");
        } else {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }

    // 3. Search Employee by ID
    private static void searchEmployee() {
        System.out.print("Enter Employee ID to search: ");
        int id = scanner.nextInt();

        for (Employee emp : employeeList) {
            if (emp.getId() == id) {
                System.out.println("Employee Found:");
                System.out.println(emp);
                return;
            }
        }
        System.out.println("Employee with ID " + id + " not found.");
    }

    // 4. Display All Employees
    private static void displayAllEmployees() {
        if (employeeList.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }

        System.out.println("\n--- Employee List ---");
        for (Employee emp : employeeList) {
            System.out.println(emp);
        }
    }

    // 5. Sort Employees by Salary
    private static void sortEmployeesBySalary() {
        if (employeeList.isEmpty()) {
            System.out.println("No employee records to sort.");
            return;
        }

        System.out.print("Sort order (1 for Ascending, 2 for Descending): ");
        int order = scanner.nextInt();

        if (order == 1) {
            employeeList.sort(Comparator.comparingDouble(Employee::getSalary));
            System.out.println("Employees sorted by salary (Low to High).");
        } else if (order == 2) {
            employeeList.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
            System.out.println("Employees sorted by salary (High to Low).");
        } else {
            System.out.println("Invalid sort order.");
            return;
        }

        displayAllEmployees();
    }
}

