
class Student {
    String name;
    int rollNumber;
    double marks;

    public Student(String name, int rollNumber, double marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    @Override 
    public String toString() {
        return "Roll No: " + rollNumber + " | Name: " + name + " | Marks: " + marks;
    }
}

public class StudentRanking {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Arjun", 101, 88.5));
        students.add(new Student("Pavithra", 102, 82.0));
        students.add(new Student("Kathir", 103, 72.8));

        Collections.sort(students, (s1, s2) -> Double.compare(s2.marks, s1.marks));

        System.out.println("Student Rankings (Highest to Lowest):");
        for(int i = 0; i < students.size(); i++) {
            System.out.println("Rank " + (i+1) + " -> " + students.get(i));
        }
    }
}