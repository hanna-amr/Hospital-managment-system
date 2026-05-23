import java.util.*;

public class HospitalSystem {

    public List<Doctor>      doctors;
    public List<Patient>     patients;
    public List<Appointment> appointments;
    public FileManager       fileManager;

    public HospitalSystem() {
        doctors      = new ArrayList<>();
        patients     = new ArrayList<>();
        appointments = new ArrayList<>();
        fileManager  = new FileManager();
    }

    // ======== DATA LOAD / SAVE ========

    public void loadData() {
        try {
            doctors      = fileManager.loadDoctors();
            patients     = fileManager.loadPatients(doctors);
            appointments = fileManager.loadAppointments(doctors, patients);
            System.out.println("Data loaded successfully.");
        } catch (Exception e) {
            System.out.println("Warning: Could not load some data. Starting fresh. (" + e.getMessage() + ")");
        }
    }

    public void saveData() {
        try {
            fileManager.saveDoctors(doctors);
            fileManager.savePatients(patients);
            fileManager.saveAppointments(appointments);
            System.out.println("Data saved successfully.");
        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // ======== DOCTOR OPERATIONS ========

    public void addDoctor(Doctor doctor) {
        for (Doctor d : doctors) {
            if (d.getDoctorId().equalsIgnoreCase(doctor.getDoctorId())) {
                System.out.println("Error: Doctor ID " + doctor.getDoctorId() + " already exists.");
                return;
            }
        }
        doctors.add(doctor);
        fileManager.saveDoctors(doctors);
        System.out.println("Doctor added: " + doctor.getName());
    }

    public Doctor findDoctorById(String id) {
        for (Doctor d : doctors) {
            if (d.getDoctorId().equalsIgnoreCase(id)) return d;
        }
        return null;
    }

    public Doctor findDoctorByUsername(String username) {
        for (Doctor d : doctors) {
            if (d.getUsername().equalsIgnoreCase(username)) return d;
        }
        return null;
    }

    public List<Doctor> getAllDoctors() { return doctors; }

    public void viewAllDoctors() {
        if (doctors.isEmpty()) { System.out.println("No doctors registered."); return; }
        System.out.println("\n===== All Doctors =====");
        for (Doctor d : doctors) d.viewprofile();
    }

    // ======== PATIENT OPERATIONS ========

    public void registerPatient(Patient patient) {
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(patient.getPatientId())) {
                System.out.println("Error: Patient ID " + patient.getPatientId() + " already exists.");
                return;
            }
        }
        patients.add(patient);
        fileManager.savePatients(patients);
        System.out.println("Patient registered: " + patient.getName());
    }

    public Patient findPatientById(String id) {
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(id)) return p;
        }
        return null;
    }

    public Patient findPatientByUsername(String username) {
        for (Patient p : patients) {
            if (p.getUsername().equalsIgnoreCase(username)) return p;
        }
        return null;
    }

    public List<Patient> getAllPatients() { return patients; }

    public void viewAllPatients() {
        if (patients.isEmpty()) { System.out.println("No patients registered."); return; }
        System.out.println("\n===== All Patients =====");
        for (Patient p : patients) p.viewPersonalInfo();
    }

    // ======== ASSIGN ========

    public void assignPatientToDoctor(String patientId, String doctorId) {
        Patient patient = findPatientById(patientId);
        if (patient == null) { System.out.println("Error: Patient not found: " + patientId); return; }

        Doctor doctor = findDoctorById(doctorId);
        if (doctor == null) { System.out.println("Error: Doctor not found: " + doctorId); return; }

        patient.setAssignedDoctor(doctor);
        doctor.addPatient(patient);
        fileManager.savePatients(patients);
        fileManager.saveDoctors(doctors);
        System.out.println("Patient " + patient.getName() + " assigned to Dr. " + doctor.getName());
    }

    // ======== APPOINTMENT OPERATIONS ========

    public void createAppointment(String appointmentId, String patientId, String doctorId,
                                   String date, String time) {
        Patient patient = findPatientById(patientId);
        if (patient == null) { System.out.println("Error: Patient not found: " + patientId); return; }

        Doctor doctor = findDoctorById(doctorId);
        if (doctor == null) { System.out.println("Error: Doctor not found: " + doctorId); return; }

        if (patient.getAssignedDoctor() == null ||
                !patient.getAssignedDoctor().getDoctorId().equalsIgnoreCase(doctorId)) {
            System.out.println("Error: Patient is not assigned to this doctor.");
            return;
        }

        if (date == null || date.trim().isEmpty()) {
            System.out.println("Error: Appointment date cannot be empty."); return;
        }
        if (time == null || time.trim().isEmpty()) {
            System.out.println("Error: Appointment time cannot be empty."); return;
        }

        for (Appointment a : appointments) {
            if (a.getDoctorId().equalsIgnoreCase(doctorId)
                    && a.getDate().equals(date)
                    && a.getTime().equals(time)
                    && !a.getStatus().equalsIgnoreCase("Cancelled")) {
                System.out.println("Error: Doctor already has an appointment at " + date + " " + time);
                return;
            }
        }

        for (Appointment a : appointments) {
            if (a.getAppointmentId().equalsIgnoreCase(appointmentId)) {
                System.out.println("Error: Appointment ID already exists."); return;
            }
        }

        Appointment appointment = new Appointment(appointmentId, patientId, doctorId, date, time, "Confirmed");
        appointments.add(appointment);
        doctor.addAppointment(appointment);
        patient.addAppointment(appointment);
        fileManager.saveAppointments(appointments);
        System.out.println("Appointment created: " + appointmentId);
    }

    public void viewAllAppointments() {
        if (appointments.isEmpty()) { System.out.println("No appointments found."); return; }
        System.out.println("\n===== All Appointments =====");
        for (Appointment a : appointments) a.Display();
    }

    public Appointment findAppointmentById(String id) {
        for (Appointment a : appointments) {
            if (a.getAppointmentId().equalsIgnoreCase(id)) return a;
        }
        return null;
    }

    public List<Appointment> getAllAppointments() { return appointments; }

    public void updateAppointmentStatus(String appointmentId, String newStatus) {
        Appointment appointment = findAppointmentById(appointmentId);
        if (appointment == null) {
            System.out.println("Error: Appointment not found: " + appointmentId); return;
        }

        if (appointment.getStatus().equalsIgnoreCase("Cancelled")
                && newStatus.equalsIgnoreCase("Completed")) {
            System.out.println("Error: A cancelled appointment cannot be marked as completed."); return;
        }

        if (!newStatus.equalsIgnoreCase("Confirmed")
                && !newStatus.equalsIgnoreCase("Completed")
                && !newStatus.equalsIgnoreCase("Cancelled")) {
            System.out.println("Error: Invalid status. Use Confirmed, Completed, or Cancelled."); return;
        }

        appointment.setStatus(newStatus);
        fileManager.saveAppointments(appointments);
        System.out.println("Appointment " + appointmentId + " updated to: " + newStatus);
    }

    public void cancelAppointment(String appointmentId, String patientId) {
        Appointment appointment = findAppointmentById(appointmentId);
        if (appointment == null) { System.out.println("Error: Appointment not found."); return; }

        if (!appointment.getPatientId().equalsIgnoreCase(patientId)) {
            System.out.println("Error: You can only cancel your own appointments."); return;
        }

        if (appointment.getStatus().equalsIgnoreCase("Cancelled")) {
            System.out.println("Appointment is already cancelled."); return;
        }

        appointment.setStatus("Cancelled");
        fileManager.saveAppointments(appointments);
        System.out.println("Appointment " + appointmentId + " cancelled.");
    }

    // ======== REPORTS ========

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
        System.out.println("\nTotal Appointments : " + appointments.size());
        System.out.println("  Confirmed  : " + confirmed);
        System.out.println("  Completed  : " + completed);
        System.out.println("  Cancelled  : " + cancelled);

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
            Doctor d = findDoctorById(entry.getKey());
            String name = (d != null) ? d.getName() : entry.getKey();
            System.out.println("  " + rank + ". Dr. " + name + " - " + entry.getValue() + " appointment(s)");
            rank++;
        }
        System.out.println("=====================================");
    }

    // ======== AUTHENTICATION ========

    public Doctor authenticateDoctor(String username, String password) {
        Doctor d = findDoctorByUsername(username);
        if (d != null && d.getPassword().equals(password)) return d;
        return null;
    }

    public Patient authenticatePatient(String username, String password) {
        Patient p = findPatientByUsername(username);
        if (p != null && p.getPassword().equals(password)) return p;
        return null;
    }
}