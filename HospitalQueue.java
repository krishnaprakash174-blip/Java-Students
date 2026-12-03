import java.util.Comparator;
import java.util.PriorityQueue;

public class HospitalQueue {
        static class Patient {
        private final int id;
        private final String name;
        private final int severity; 
        private final long arrivalOrder;

        public Patient(int id, String name, int severity, long arrivalOrder) {
            if (severity < 1 || severity > 5) {
                throw new IllegalArgumentException("Severity must be between 1 and 5.");
            }
            this.id = id;
            this.name = name;
            this.severity = severity;
            this.arrivalOrder = arrivalOrder;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public int getSeverity() {
            return severity;
        }

        public long getArrivalOrder() {
            return arrivalOrder;
        }

        @Override
        public String toString() {
            return String.format("Patient[id=%d, name='%s', severity=%d, arrival=%d]",
                    id, name, severity, arrivalOrder);
        }
    }

    static class PatientManager {
        private long nextArrivalOrder = 1;
        private final PriorityQueue<Patient> waitingList;

        public PatientManager() {
            Comparator<Patient> triageOrder = Comparator
                    .comparingInt(Patient::getSeverity).reversed() 
                    .thenComparingLong(Patient::getArrivalOrder); 
            this.waitingList = new PriorityQueue<>(triageOrder);
        }

        public void addPatient(int id, String name, int severity) {
            Patient patient = new Patient(id, name, severity, nextArrivalOrder++);
            waitingList.offer(patient);
            System.out.println("Admitted: " + patient);
        }

        public Patient peekNextPatient() {
            return waitingList.peek();
        }

        public Patient treatNextPatient() {
            Patient next = waitingList.poll();
            if (next != null) {
                System.out.println("Treating: " + next);
            } else {
                System.out.println("No patients waiting.");
            }
            return next;
        }

        public int getWaitingCount() {
            return waitingList.size();
        }
    }

    public static void main(String[] args) {
        PatientManager manager = new PatientManager();

        manager.addPatient(101, "Aarav", 2);
        manager.addPatient(102, "Diya", 5);
        manager.addPatient(103, "Kabir", 1);
        manager.addPatient(104, "Meera", 5);
        manager.addPatient(105, "Rohan", 3);

        System.out.println("\nNext up (peek): " + manager.peekNextPatient());
        System.out.println("Waiting count: " + manager.getWaitingCount() + "\n");

        while (manager.getWaitingCount() > 0) {
            manager.treatNextPatient();
        }
    }
}
