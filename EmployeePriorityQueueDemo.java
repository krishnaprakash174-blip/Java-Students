import java.util.Comparator;
import java.util.PriorityQueue;

class Employee {
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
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

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
    }
}

public class EmployeePriorityQueueDemo {
    public static void main(String[] args) {
        PriorityQueue<Employee> minSalaryQueue = new PriorityQueue<>(
            Comparator.comparingDouble(Employee::getSalary)
        );

        PriorityQueue<Employee> maxSalaryQueue = new PriorityQueue<>(
            Comparator.comparingDouble(Employee::getSalary).reversed()
        );

        maxSalaryQueue.offer(new Employee(101, "Abinaya", 71000.0));
        maxSalaryQueue.offer(new Employee(102, "Rohit", 125000.0));
        maxSalaryQueue.offer(new Employee(103, "Vinay", 65000.0));
        maxSalaryQueue.offer(new Employee(104, "Kishore", 85000.0));

        System.out.println("Processing employees from highest to lowest salary:");
        while (!maxSalaryQueue.isEmpty()) {
            Employee emp = maxSalaryQueue.poll();
            System.out.println("Processing -> " + emp);
    }        
}
}