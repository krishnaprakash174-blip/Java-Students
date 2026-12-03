import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Student {
    private String id;
    private String name;
    private List<Course> enrolledCourses;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.enrolledCourses = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void enrollCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    public void displayDetails() {
        System.out.println("Student ID: " + id + " | Name: " + name);
        if (enrolledCourses.isEmpty()) {
            System.out.println("  Enrolled Courses: None");
        } else {
            System.out.println("  Enrolled Courses:");
            for (Course c : enrolledCourses) {
                String teacherName = (c.getTeacher() != null) ? c.getTeacher().getName() : "Unassigned";
                System.out.println("    - " + c.getCode() + ": " + c.getTitle() + " (Teacher: " + teacherName + ")");
            }
        }
    }
}

class Teacher {
    private String id;
    private String name;
    private String specialization;

    public Teacher(String id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }
}

class Course {
    private String code;
    private String title;
    private Teacher teacher;

    public Course(String code, String title) {
        this.code = code;
        this.title = title;
        this.teacher = null;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }
}

class SchoolManagementSystem {
    private Map<String, Student> students = new HashMap<>();
    private Map<String, Teacher> teachers = new HashMap<>();
    private Map<String, Course> courses = new HashMap<>();

    public void registerStudent(String id, String name) {
        if (students.containsKey(id)) {
            System.out.println("Student ID already exists: " + id);
            return;
        }
        students.put(id, new Student(id, name));
        System.out.println("Registered student: " + name + " (" + id + ")");
    }

    public void addTeacher(String id, String name, String specialization) {
        if (teachers.containsKey(id)) {
            System.out.println("Teacher ID already exists: " + id);
            return;
        }
        teachers.put(id, new Teacher(id, name, specialization));
        System.out.println("Added teacher: " + name + " (" + id + ")");
    }

    public void addCourse(String code, String title) {
        if (courses.containsKey(code)) {
            System.out.println("Course code already exists: " + code);
            return;
        }
        courses.put(code, new Course(code, title));
        System.out.println("Added course: " + title + " (" + code + ")");
    }

    public void assignTeacher(String teacherId, String courseCode) {
        Teacher teacher = teachers.get(teacherId);
        Course course = courses.get(courseCode);

        if (teacher == null) {
            System.out.println("Teacher not found: " + teacherId);
            return;
        }
        if (course == null) {
            System.out.println("Course not found: " + courseCode);
            return;
        }

        course.setTeacher(teacher);
        System.out.println("Assigned " + teacher.getName() + " to " + course.getTitle());
    }

    public void enrollStudentInCourse(String studentId, String courseCode) {
        Student student = students.get(studentId);
        Course course = courses.get(courseCode);

        if (student == null) {
            System.out.println("Student not found: " + studentId);
            return;
        }
        if (course == null) {
            System.out.println("Course not found: " + courseCode);
            return;
        }

        student.enrollCourse(course);
        System.out.println("Enrolled " + student.getName() + " in " + course.getTitle());
    }

    public void displayStudentDetails(String studentId) {
        Student student = students.get(studentId);
        if (student == null) {
            System.out.println("Student not found: " + studentId);
            return;
        }
        student.displayDetails();
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        for (Student student : students.values()) {
            student.displayDetails();
        }
    }

    public static void main(String[] args) {
        SchoolManagementSystem sms = new SchoolManagementSystem();

        sms.registerStudent("S101", "Aarav Sharma");
        sms.registerStudent("S102", "Priya Nair");

        sms.addTeacher("T201", "Dr. Ramesh Kumar", "Mathematics");
        sms.addTeacher("T202", "Prof. Kavitha Rao", "Computer Science");

        sms.addCourse("C301", "Calculus I");
        sms.addCourse("C302", "Data Structures");

        sms.assignTeacher("T201", "C301");
        sms.assignTeacher("T202", "C302");

        sms.enrollStudentInCourse("S101", "C301");
        sms.enrollStudentInCourse("S101", "C302");
        sms.enrollStudentInCourse("S102", "C302");

        System.out.println("\n--- Student Details ---");
        sms.displayStudentDetails("S101");
        sms.displayStudentDetails("S102");
    }
}