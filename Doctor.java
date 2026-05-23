

import java.util.*;

public class Doctor extends User {

   

    public String doctorId;
    public String patientId;
    public String specialization;
    public String department;
    public ArrayList<Patient>     patients;
    public ArrayList<Appointment> appointments;   // FIX: was ArrayList<String>, now Appointment

    public Doctor(String id , String name,
                  String username, String password, String phone, String specialization, String department) {
        super(name, username, password, phone, id);
        this.specialization = specialization;
        this.department     = department;
        this.doctorId       = id;
        this.patients       = new ArrayList<>();
        this.appointments   = new ArrayList<>();
    }

    public Doctor() {
        this.patients     = new ArrayList<>();
        this.appointments = new ArrayList<>();
    }
   // private ArrayList<Patient> patients = new ArrayList<>();
public ArrayList<Patient> getPatients() {
    return patients;
}
  public String getPatientId()   { return patientId; }
    // ---- Setters / Getters ----
    public void setSpecialization(String s) { this.specialization = s; }
    public void setDepartment(String d)     { this.department = d; }
    public String getSpecialization()       { return specialization; }
    public String getDepartment()           { return department; }
    public String getDoctorId()             { return doctorId; }

    //public ArrayList<Patient>     getPatients()     { return patients; }
    public ArrayList<Appointment> getAppointments() { return appointments; }

    // FIX: addPatient was throwing UnsupportedOperationException
    public void addPatient(Patient patient) {
        patients.add(patient);
        System.out.println("Patient added successfully.");
    }

    // FIX: addAppointment was throwing UnsupportedOperationException
    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
        System.out.println("Appointment added successfully.");
    }

    public void viewprofile() {
        super.Display();
        System.out.println("Specialization: " + specialization);
        System.out.println("Department: "     + department);
    }

    public void viewpatients() {
        if (patients.isEmpty()) {
            System.out.println("No Patients.");
        } else {
            System.out.println("Assigned patients:");
            for (Patient p : patients) {
                System.out.println("ID: " + p.getPatientId() + " , Name: " + p.getName());
            }
        }
    }

    public void viewappointments() {
        if (appointments.isEmpty()) {
            System.out.println("No Appointments found.");
        } else {
            System.out.println("Appointments:");
            for (Appointment a : appointments) {
                a.Display();
            }
        }
    }

    public void updateappointmentstatus(String appointmentId, String newStatus) {
        for (Appointment a : appointments) {
            if (a.getAppointmentId().equals(appointmentId)) {

                // FIX: validate cancelled -> completed rule
                if (a.getStatus().equalsIgnoreCase("Cancelled")
                        && newStatus.equalsIgnoreCase("Completed")) {
                    System.out.println("Error: A cancelled appointment cannot be marked as completed.");
                    return;
                }

                String oldLine = a.toString();
                a.setStatus(newStatus);
                FileManager.updateLine("appointments.txt", oldLine, a.toString());
                System.out.println("Appointment status updated successfully.");
                return;
            }
        }
        System.out.println("Appointment not found.");
    }

    public Patient getpatientbyID(String id) {
        for (Patient p : patients) {
            if (p.getPatientId().equals(id)) {   // FIX: was == (reference compare), now .equals()
                return p;
            }
        }
        return null;
    }

    public void viewpatientbyID(String id) {
        Patient p = getpatientbyID(id);
        if (p != null) {
            System.out.println("--- Patient Information ---");
            System.out.println("ID: "     + p.getPatientId());
            System.out.println("Name: "   + p.getName());
            System.out.println("Age: "    + p.getAge());
            System.out.println("Gender: " + p.getGender());
            System.out.println("Phone: "  + p.getPhoneNumber());
        } else {
            System.out.println("Patient not found.");
        }
    }

    @Override
    public String toString() {
        return doctorId + "," + getName() + "," + getUsername() + "," +
               getPassword() + "," + specialization + "," + department + "," + getPhone();
    }
}