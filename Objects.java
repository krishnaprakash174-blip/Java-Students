import java.util.*;

class Employee {
    private int id;
    private String name;
    private String department;

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return id == employee.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override 
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', department='" + department + "'}";
    }
}

public class Objects {
    public static void main(String[] args) {
        Set<Employee> employees = new HashSet<>();
        employees.add(new Employee(101, "Arjun", "Engineering"));
        employees.add(new Employee(102, "Priya", "Marketing"));
        employees.add(new Employee(103, "Vikram", "HR"));

        employees.add(new Employee(101, "Arjun Kumar", "IT"));

        System.out.println("Unique Employees in HashSet:");
        for (Employee emp : employees) {
            System.out.println(emp);
    }
}
}
