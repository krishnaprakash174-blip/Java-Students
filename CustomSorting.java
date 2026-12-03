import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int getId() {return id;}
    public String getName() {return name;}
    public double getSalary() {return salary;}

    @Override 
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
    }
}

public class CustomSorting {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Alice", 71000));
        employees.add(new Employee(102, "James", 52000));
        employees.add(new Employee(103, "Antony", 45000));

        employees.sort(Comparator.comparingDouble(Employee::getSalary));
        System.out.println("Ascending: " + employees);

        employees.sort(Comparator.comparingDouble(Employee::getSalary).reversed());
        System.out.println("Descending: " + employees);
    }
}
