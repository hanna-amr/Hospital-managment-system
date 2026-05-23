import java.util.*;

public class Admin extends User {

    public ArrayList<Doctor>      doctors;
    public ArrayList<Patient>     patients;
    public ArrayList<Appointment> appointments;

    public Admin(String name, String username, String password, String phone, String id,
                 ArrayList<Doctor> doctors, ArrayList<Patient> patients,
                 ArrayList<Appointment> appointments) {
        super(name, username, password, phone, id);
        this.doctors      = doctors;
        this.patients     = patients;
        this.appointments = appointments;
    }

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
        FileManager.appendToFile("doctors.txt", doctor.toString());
        System.out.println("Doctor added: " + doctor.getName());
    }

    public void registerPatient(Patient patient) {
        patients.add(patient);
        FileManager.appendToFile("patients.txt", patient.toString());
        System.out.println("Patient registered: " + patient.getName());
    }

    public void assignPatientToDoctor(String patientId, String doctorId) {
        Patient p = findPatient(patientId);
        Doctor  d = findDoctor(doctorId);
        if (p == null || d == null) {
            System.out.println("Patient or Doctor not found.");
            return;
        }
        p.setAssignedDoctor(d);
        d.addPatient(p);
        System.out.println("Assigned " + p.getName() + " to Dr. " + d.getName());
    }

    public void createAppointment(Appointment a) {
        if (a.getDate() == null || a.getDate().isEmpty()
                || a.getTime() == null || a.getTime().isEmpty()) {
            System.out.println("Invalid date/time.");
            return;
        }
        appointments.add(a);
        FileManager.appendToFile("appointments.txt", a.toString());
        System.out.println("Appointment created: " + a.getAppointmentId());
    }

    public void viewDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }
        for (Doctor d : doctors) { d.viewprofile(); }
    }

    public void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }
        for (Patient p : patients) { p.viewPersonalInfo(); }
    }

    public void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        for (Appointment a : appointments) { a.Display(); }
    }

    // FIX: was "if (if (d.getId()..." syntax error
    public Patient findPatient(String id) {
        for (Patient p : patients) {
            if (p.getPatientId().equals(id)) return p;
        }
        return null;
    }

    public Doctor findDoctor(String id) {
        for (Doctor d : doctors) {
            if (d.getDoctorId().equals(id)) return d;
        }
        return null;
    }

    public void searchPatientById(String id) {
        Patient p = findPatient(id);
        if (p != null) p.viewPersonalInfo();
        else System.out.println("Patient not found.");
    }

    public void searchDoctorById(String id) {
        Doctor d = findDoctor(id);
        if (d != null) d.viewprofile();
        else System.out.println("Doctor not found.");
    }

    public void generateReports() {
        System.out.println("\n========== Hospital Report ==========");
        System.out.println("Total Doctors  : " + doctors.size());
        System.out.println("Total Patients : " + patients.size());

        int confirmed = 0, completed = 0, cancelled = 0;
        for (Appointment a : appointments) {
            switch (a.getStatus().toLowerCase()) {
                case "confirmed": confirmed++; break;
                case "completed": completed++; break;
                case "cancelled": cancelled++; break;
            }
        }
        System.out.println("\nTotal Appointments: " + appointments.size());
        System.out.println("  Confirmed : " + confirmed);
        System.out.println("  Completed : " + completed);
        System.out.println("  Cancelled : " + cancelled);

        // Top 3 doctors
        Map<String, Integer> countMap = new HashMap<>();
        for (Doctor d : doctors) countMap.put(d.getDoctorId(), 0);
        for (Appointment a : appointments) {
            if (!a.getStatus().equalsIgnoreCase("Cancelled")) {
                countMap.put(a.getDoctorId(),
                        countMap.getOrDefault(a.getDoctorId(), 0) + 1);
            }
        }
        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(countMap.entrySet());
        sorted.sort((x, y) -> y.getValue() - x.getValue());

        System.out.println("\nTop 3 Doctors by Appointments:");
        int rank = 1;
        for (Map.Entry<String, Integer> entry : sorted) {
            if (rank > 3) break;
            Doctor d = findDoctor(entry.getKey());
            String name = (d != null) ? d.getName() : entry.getKey();
            System.out.println("  " + rank + ". Dr. " + name + " - " + entry.getValue() + " appointment(s)");
            rank++;
        }
        System.out.println("=====================================");
    }
}