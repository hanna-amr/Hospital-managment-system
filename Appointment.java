

public class Appointment {

    public String appointmentId;   // FIX: was int, changed to String to match "A001" format
   private String time;
     private String date;
     private String status;
     private String doctorId;        // FIX: store IDs as strings (no object refs needed for file I/O)
     private String patientId;
     private Doctor doctor;
     private Patient patient;

    // FIX: main constructor used by HospitalSystem.createAppointment()
    public Appointment(String appointmentId, String patientId, String doctorId,
                       String date, String time, String status) {
        this.appointmentId = appointmentId;
        this.patientId     = patientId;
        this.doctorId      = doctorId;
        this.date          = date;
        this.time          = time;
        this.status        = status;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    

    public Appointment() {
    }

    // FIX: constructor that takes actual objects (used when loading from memory)
    public Appointment(String appointmentId, String time, String date,
                       String status, Patient patient, Doctor doctor) {
        this.appointmentId = appointmentId;
        this.time          = time;
        this.date          = date;
        this.status        = status;
        this.patient       = patient;
        this.doctor        = doctor;
        this.patientId     = (patient != null) ? patient.getPatientId() : "";
        this.doctorId      = (doctor  != null) ? doctor.getDoctorId()   : "";
    }
//    public void setDoctorId(String doctorId) {
//        this.doctorId = doctorId;
//    }
//
//    public void setDate(String date) {
//        this.date = date;
//    }
//
//    public void setTime(String time) {
//        this.time = time;
//    }

    public String getAppointmentId() { return appointmentId; }
    public String getDate()          { return date; }
    public String getTime()          { return time; }
    public String getStatus()        { return status; }
    public Patient getPatient()      { return patient; }
    public Doctor  getDoctor()       { return doctor; }

    public String getDoctorId() {
        return (doctor != null) ? doctor.getDoctorId() : doctorId;
    }

    public String getPatientId() {
        return (patient != null) ? patient.getPatientId() : patientId;
    }

    public void setStatus(String status) { this.status = status; }

    public void Display() {
        System.out.println("*****Appointment*****");
        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Doctor ID      : " + getDoctorId());
        System.out.println("Patient ID     : " + getPatientId());
        System.out.println("Date  : " + date);
        System.out.println("Time  : " + time);
        System.out.println("Status: " + status);
    }

    @Override
    public String toString() {
        return appointmentId + "," + getPatientId() + "," +
               getDoctorId() + "," + date + "," + time + "," + status;
    }

    public void setPatientId(String patientId) {
        this.patientId=patientId;
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
  public void setDoctorId(String doctorId) {
    this.doctorId = doctorId;
}

public void setDate(String date) {
    this.date = date;
}

public void setTime(String time) {
    this.time = time;
}
}