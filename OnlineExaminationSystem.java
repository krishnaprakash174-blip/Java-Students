import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Scanner;

// 1. Student Class
class Student {
    private int id;
    private String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

// 2. Question Class
class Question {
    private String questionText;
    private String[] options;
    private int correctOption; // 1-based index (1 to 4)
    private int marks;

    public Question(String questionText, String[] options, int correctOption, int marks) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
        this.marks = marks;
    }

    public void displayQuestion(int qNumber) {
        System.out.println("\nQ" + qNumber + ". " + questionText + " (" + marks + " Marks)");
        for (int i = 0; i < options.length; i++) {
            System.out.println("  " + (i + 1) + ". " + options[i]);
        }
    }

    public boolean isCorrect(int userAnswer) {
        return userAnswer == correctOption;
    }

    public int getMarks() {
        return marks;
    }
}

// 3. Result Class (Implements Comparable for PriorityQueue Ranking)
class Result implements Comparable<Result> {
    private Student student;
    private int totalScore;
    private int maxScore;

    public Result(Student student, int totalScore, int maxScore) {
        this.student = student;
        this.totalScore = totalScore;
        this.maxScore = maxScore;
    }

    public Student getStudent() {
        return student;
    }

    public int getTotalScore() {
        return totalScore;
    }

    // Sort in descending order of score (Highest marks first)
    @Override
    public int compareTo(Result other) {
        return Integer.compare(other.totalScore, this.totalScore);
    }

    @Override
    public String toString() {
        return String.format("ID: %-4d | Name: %-15s | Score: %d/%d", 
                student.getId(), student.getName(), totalScore, maxScore);
    }
}

// 4. Exam Class (Manages Questions, Execution, and Rankings)
class Exam {
    private String examTitle;
    private ArrayList<Question> questionBank;
    private PriorityQueue<Result> leaderboard;

    public Exam(String examTitle) {
        this.examTitle = examTitle;
        this.questionBank = new ArrayList<>();
        this.leaderboard = new PriorityQueue<>();
    }

    // Store questions in ArrayList
    public void addQuestion(Question q) {
        questionBank.add(q);
    }

    // Conduct examination and calculate marks
    public void conductExam(Student student, Scanner scanner) {
        System.out.println("\n==========================================");
        System.out.println("Starting " + examTitle + " for: " + student.getName());
        System.out.println("==========================================");

        int scoredMarks = 0;
        int totalPossibleMarks = 0;

        for (int i = 0; i < questionBank.size(); i++) {
            Question q = questionBank.get(i);
            totalPossibleMarks += q.getMarks();
            q.displayQuestion(i + 1);

            System.out.print("Enter your answer (1-4): ");
            int answer = scanner.nextInt();

            if (q.isCorrect(answer)) {
                scoredMarks += q.getMarks();
            }
        }

        // Store result in PriorityQueue
        Result result = new Result(student, scoredMarks, totalPossibleMarks);
        leaderboard.add(result);
        System.out.println("\nExam submitted! " + student.getName() + " scored: " + scoredMarks + "/" + totalPossibleMarks);
    }

    // Generate rankings using PriorityQueue
    public void displayRankings() {
        System.out.println("\n==========================================");
        System.out.println("       FINAL EXAM RANKINGS (" + examTitle + ")");
        System.out.println("==========================================");

        if (leaderboard.isEmpty()) {
            System.out.println("No students have taken the exam yet.");
            return;
        }

        // Create a temporary copy so polling doesn't empty the original leaderboard
        PriorityQueue<Result> tempQueue = new PriorityQueue<>(leaderboard);
        int rank = 1;
        while (!tempQueue.isEmpty()) {
            System.out.println("Rank #" + rank + " -> " + tempQueue.poll());
            rank++;
        }
    }
}

// 5. Main Class to run the system
public class OnlineExaminationSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Initialize Exam
        Exam javaExam = new Exam("Core Java Assessment");

        // Add Questions to ArrayList
        javaExam.addQuestion(new Question(
            "Which collection class allows duplicate elements and maintains insertion order?",
            new String[]{"HashSet", "ArrayList", "TreeMap", "PriorityQueue"},
            2, 5
        ));

        javaExam.addQuestion(new Question(
            "Which interface must a class implement to define natural ordering in a PriorityQueue?",
            new String[]{"Serializable", "Cloneable", "Comparable", "Runnable"},
            3, 5
        ));

        javaExam.addQuestion(new Question(
            "What is the default initial capacity of an ArrayList in Java?",
            new String[]{"5", "10", "16", "20"},
            2, 5
        ));

        // Register Students
        Student s1 = new Student(101, "Aarav");
        Student s2 = new Student(102, "Diya");
        Student s3 = new Student(103, "Rohan");

        // Conduct Exams
        javaExam.conductExam(s1, scanner);
        javaExam.conductExam(s2, scanner);
        javaExam.conductExam(s3, scanner);

        // Display Final Rankings
        javaExam.displayRankings();

        scanner.close();
    }
}
