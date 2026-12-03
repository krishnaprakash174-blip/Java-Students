import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Scanner;

// 1. Patient Class
class Patient {
    private int id;
    private String name;
    private int age;
    private String condition;
    private boolean isEmergency;

    public Patient(int id, String name, int age, String condition, boolean isEmergency) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.condition = condition;
        this.isEmergency = isEmergency;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public boolean isEmergency() { return isEmergency; }

    @Override
    public String toString() {
        String type = isEmergency ? "[EMERGENCY]" : "[Regular]";
        return "ID: " + id + " | Name: " + name + " | Age: " + age + 
               " | Condition: " + condition + " " + type;
    }
}

// 2. Doctor Class
class Doctor {
    private int id;
    private String name;
    private String specialization;

    public Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }

    @Override
    public String toString() {
        return "Dr. " + name + " (ID: " + id + ", Spec: " + specialization + ")";
    }
}

// 3. Appointment Class (Implements Comparable for PriorityQueue)
class Appointment implements Comparable<Appointment> {
    private static int counter = 100;
    private int appointmentId;
    private Patient patient;
    private Doctor doctor;
    private String timeSlot;

    public Appointment(Patient patient, Doctor doctor, String timeSlot) {
        this.appointmentId = ++counter;
        this.patient = patient;
        this.doctor = doctor;
        this.timeSlot = timeSlot;
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }

    // Prioritizes Emergency patients over Regular patients
    @Override
    public int compareTo(Appointment other) {
        if (this.patient.isEmergency() && !other.patient.isEmergency()) {
            return -1; // This appointment comes first
        } else if (!this.patient.isEmergency() && other.patient.isEmergency()) {
            return 1;  // Other appointment comes first
        }
        return Integer.compare(this.appointmentId, other.appointmentId); // FIFO for same priority
    }

    @Override
    public String toString() {
        String status = patient.isEmergency() ? "PRIORITY: HIGH (Emergency)" : "PRIORITY: Normal";
        return "Appt #" + appointmentId + " | " + status + "\n   Patient: " + patient.getName() + 
               " -> Assigned Doctor: " + doctor + " | Slot: " + timeSlot;
    }
}

// 4. Main Hospital Management System
public class HospitalManagementSystem {
    // ArrayLists to store registered entities
    private static ArrayList<Patient> patients = new ArrayList<>();
    private static ArrayList<Doctor> doctors = new ArrayList<>();
    
    // PriorityQueue to manage and process appointments by urgency
    private static PriorityQueue<Appointment> appointmentQueue = new PriorityQueue<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Pre-populating some doctors
        doctors.add(new Doctor(1, "Arjun Sharma", "Cardiology"));
        doctors.add(new Doctor(2, "Priya Nair", "General Medicine"));
        doctors.add(new Doctor(3, "Vikram Rao", "Emergency & Trauma"));

        while (true) {
            System.out.println("\n=== HOSPITAL MANAGEMENT SYSTEM ===");
            System.out.println("1. Register Patient");
            System.out.println("2. Add Doctor");
            System.out.println("3. Schedule Appointment (Assign Doctor)");
            System.out.println("4. Process Next Appointment (Emergency First)");
            System.out.println("5. View All Registered Patients & Doctors");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    registerPatient(scanner);
                    break;
                case 2:
                    addDoctor(scanner);
                    break;
                case 3:
                    scheduleAppointment(scanner);
                    break;
                case 4:
                    processNextAppointment();
                    break;
                case 5:
                    viewRecords();
                    break;
                case 6:
                    System.out.println("Exiting system...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Requirement 1: Register patients
    private static void registerPatient(Scanner scanner) {
        System.out.print("Enter Patient ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Patient Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Medical Condition: ");
        String condition = scanner.nextLine();
        System.out.print("Is this an Emergency? (true/false): ");
        boolean isEmergency = scanner.nextBoolean();

        Patient newPatient = new Patient(id, name, age, condition, isEmergency);
        patients.add(newPatient);
        System.out.println("Patient registered successfully!");
    }

    // Helper to add doctors
    private static void addDoctor(Scanner scanner) {
        System.out.print("Enter Doctor ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter Doctor Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Specialization: ");
        String spec = scanner.nextLine();

        doctors.add(new Doctor(id, name, spec));
        System.out.println("Doctor added successfully!");
    }

    // Requirement 2 & 3: Assign doctors & Schedule appointments
    private static void scheduleAppointment(Scanner scanner) {
        if (patients.isEmpty() || doctors.isEmpty()) {
            System.out.println("Ensure both patients and doctors are registered first.");
            return;
        }

        System.out.print("Enter Patient ID: ");
        int pId = scanner.nextInt();
        Patient selectedPatient = null;
        for (Patient p : patients) {
            if (p.getId() == pId) {
                selectedPatient = p;
                break;
            }
        }

        if (selectedPatient == null) {
            System.out.println("Patient not found!");
            return;
        }

        System.out.println("Available Doctors:");
        for (Doctor d : doctors) {
            System.out.println(" - " + d);
        }
        System.out.print("Enter Doctor ID to assign: ");
        int dId = scanner.nextInt();
        scanner.nextLine();

        Doctor selectedDoctor = null;
        for (Doctor d : doctors) {
            if (d.getId() == dId) {
                selectedDoctor = d;
                break;
            }
        }

        if (selectedDoctor == null) {
            System.out.println("Doctor not found!");
            return;
        }

        System.out.print("Enter Time Slot (e.g., 10:30 AM): ");
        String slot = scanner.nextLine();

        Appointment appt = new Appointment(selectedPatient, selectedDoctor, slot);
        appointmentQueue.offer(appt);
        System.out.println("Appointment scheduled! Added to queue.");
    }

    // Requirement 4: Process emergency patients first
    private static void processNextAppointment() {
        if (appointmentQueue.isEmpty()) {
            System.out.println("No pending appointments in the queue.");
            return;
        }

        Appointment next = appointmentQueue.poll(); // Retrieves highest priority appointment
        System.out.println("\n>>> NOW TREATING / PROCESSING <<<");
        System.out.println(next);
    }

    private static void viewRecords() {
        System.out.println("\n--- Registered Patients ---");
        if (patients.isEmpty()) System.out.println("None");
        for (Patient p : patients) System.out.println(p);

        System.out.println("\n--- Registered Doctors ---");
        for (Doctor d : doctors) System.out.println(d);
        
        System.out.println("\n--- Pending Appointments Count: " + appointmentQueue.size() + " ---");
    }
}
