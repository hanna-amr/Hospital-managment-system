import java.util.*;

public class Patient extends User {

    public String patientId;
    public int    age;
    public String gender;
    public String phoneNumber;
    public Doctor assignedDoctor;                  // FIX: was String, now Doctor object
    public ArrayList<Appointment> appointments;    // FIX: was ArrayList<String>, now Appointment

    public Patient(String patientId, String name, String username, String password,
                   int age, String gender, String phoneNumber) {
        super(name, username, password, phoneNumber, patientId);
        this.patientId     = patientId;
        this.age           = age;
        this.gender        = gender;
        this.phoneNumber   = phoneNumber;
        this.assignedDoctor = null;
        this.appointments  = new ArrayList<>();
    }

    public Patient() {
    }

    // FIX: extra constructor used by fromString() when loading from file (doctor assigned later)
    public Patient(String patientId, String name, String username, String password,
                   int age, String gender, String phoneNumber, String ignoredDoctorId) {
        this(patientId, name, username, password, age, gender, phoneNumber);
    }
   public String getDoctorId()             {  String doctorId = null;
return doctorId; }
    // ---- View methods ----
    public void viewPersonalInfo() {
        System.out.println("****** Patient Info *******");
        System.out.println("ID       : " + patientId);
        System.out.println("Name     : " + getName());
        System.out.println("Username : " + getUsername());
        System.out.println("Age      : " + age);
        System.out.println("Gender   : " + gender);
        System.out.println("Phone    : " + phoneNumber);
    }

    public void viewAssignedDoctor() {
        if (assignedDoctor == null) {
            System.out.println("No doctor assigned yet.");
        } else {
            System.out.println("Assigned Doctor: " + assignedDoctor.getName() +
                               " (ID: " + assignedDoctor.getDoctorId() + ")");
        }
    }

    public void viewAppointments() {
        System.out.println("****** Appointments *******");
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            for (Appointment a : appointments) {
                a.Display();
            }
        }
    }

    // FIX: was checking assignedDoctor.isEmpty() on a Doctor object (type error)
    public void bookAppointment(Appointment appointment) {
        if (assignedDoctor == null) {
            System.out.println("You must be assigned to a doctor first!");
            return;
        }
        appointments.add(appointment);
        System.out.println("Appointment booked successfully: " + appointment.getAppointmentId());
    }

    public void cancelAppointment(String appointmentId) {
        for (int i = 0; i < appointments.size(); i++) {
            if (appointments.get(i).getAppointmentId().equals(appointmentId)) {
                appointments.get(i).setStatus("Cancelled");
                System.out.println("Appointment cancelled: " + appointmentId);
                return;
            }
        }
        System.out.println("Appointment not found.");
    }

    // FIX: addAppointment was throwing UnsupportedOperationException
    public void addAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    public boolean login(String username, String password) {
        return getUsername().equals(username) && getPassword().equals(password);
    }

    // ---- Getters / Setters ----
    public String getPatientId()   { return patientId; }
    public int    getAge()         { return age; }
    public String getGender()      { return gender; }
    public String getPhoneNumber() { return phoneNumber; }

    public Doctor getAssignedDoctor() { return assignedDoctor; }

    // FIX: setAssignedDoctor was throwing UnsupportedOperationException
    public void setAssignedDoctor(Doctor d) { this.assignedDoctor = d; }

    public ArrayList<Appointment> getAppointmentsList() { return appointments; }

    @Override
    public String toString() {
        String docId = (assignedDoctor != null) ? assignedDoctor.getDoctorId() : "None";
        return patientId + "," + getName() + "," + getUsername() + "," + getPassword() + ","
               + age + "," + gender + "," + phoneNumber + "," + docId;
    }

    public static Patient fromString(String line) {
        String[] parts = line.split(",");
        return new Patient(
            parts[0],           // patientId
            parts[1],           // name
            parts[2],           // username
            parts[3],           // password
            Integer.parseInt(parts[4]),  // age
            parts[5],           // gender
            parts[6],           // phone
            parts.length > 7 ? parts[7] : "None"   // doctorId (assigned later)
        );
    }
}