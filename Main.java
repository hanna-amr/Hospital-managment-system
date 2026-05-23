

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HospitalSystem system = new HospitalSystem();
        system.loadData();

        while (true) {
            System.out.println("\n**** MAIN MENU ****");
            System.out.println("1. Login as Admin");
            System.out.println("2. Login as Doctor");
            System.out.println("3. Login as Patient");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    adminMenu(system, input);
                    break;
                case 2:
                    System.out.print("Username: ");
                    String dUser = input.nextLine();
                    System.out.print("Password: ");
                    String dPass = input.nextLine();
                    Doctor doctor = system.authenticateDoctor(dUser, dPass);
                    if (doctor != null) {
                        doctorMenu(system, doctor, input);
                    } else {
                        System.out.println("Invalid login.");
                    }
                    break;
                case 3:
                    System.out.print("Username: ");
                    String pUser = input.nextLine();
                    System.out.print("Password: ");
                    String pPass = input.nextLine();
                    Patient patient = system.authenticatePatient(pUser, pPass);
                    if (patient != null) {
                        patientMenu(system, patient, input);
                    } else {
                        System.out.println("Invalid login.");
                    }
                    break;
                case 4:
                    system.saveData();
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void adminMenu(HospitalSystem system, Scanner input) {
        while (true) {
            System.out.println("\n**** ADMIN MENU ****");
            System.out.println("1. Add Doctor");
            System.out.println("2. Register Patient");
            System.out.println("3. Assign Patient to Doctor");
            System.out.println("4. Create Appointment");
            System.out.println("5. View All Doctors");
            System.out.println("6. View All Patients");
            System.out.println("7. View All Appointments");
            System.out.println("8. Search Patient by ID");       // FIX: أضفت الخيارين دول
            System.out.println("9. Search Doctor by ID");
            System.out.println("10. Generate Reports");
            System.out.println("11. Save Data");
            System.out.println("12. Logout");
            System.out.print("Choose: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Doctor ID: ");
                    String id = input.nextLine();
                    System.out.print("Name: ");
                    String name = input.nextLine();
                    System.out.print("Username: ");
                    String username = input.nextLine();
                    System.out.print("Password: ");
                    String password = input.nextLine();
                    System.out.print("Phone: ");
                    String phone = input.nextLine();
                    System.out.print("Specialization: ");
                    String spec = input.nextLine();
                    System.out.print("Department: ");
                    String dept = input.nextLine();

                    Doctor d = new Doctor(spec, dept, name, username, password, phone, id);
                    system.addDoctor(d);
                    break;

                case 2:
                    System.out.print("Patient ID: ");
                    String pid = input.nextLine();
                    System.out.print("Name: ");
                    String pname = input.nextLine();
                    System.out.print("Username: ");
                    String pusername = input.nextLine();
                    System.out.print("Password: ");
                    String ppassword = input.nextLine();
                    System.out.print("Age: ");
                    int age = Integer.parseInt(input.nextLine()); // FIX: كان String، الـ Patient constructor بياخد int
                    System.out.print("Gender: ");
                    String gender = input.nextLine();
                    System.out.print("Phone: ");
                    String pphone = input.nextLine();

                    Patient p = new Patient(pid, pname, pusername, ppassword, age, gender, pphone);  // FIX: شيلنا الـ "" الزيادة
                    system.registerPatient(p);
                    break;

                case 3:
                    System.out.print("Patient ID: ");
                    String patientId = input.nextLine();
                    System.out.print("Doctor ID: ");
                    String doctorId = input.nextLine();
                    system.assignPatientToDoctor(patientId, doctorId);
                    break;  // FIX: كان ناقص break فكان بيكمل على case 4 تلقائياً

                case 4:
                    System.out.print("Appointment ID: ");
                    String aid = input.nextLine();
                    System.out.print("Patient ID: ");
                    String apid = input.nextLine();
                    System.out.print("Doctor ID: ");
                    String adid = input.nextLine();
                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = input.nextLine();
                    System.out.print("Time (HH:MM): ");
                    String time = input.nextLine();
                    system.createAppointment(aid, apid, adid, date, time);
                    break;

                case 5:
                    system.viewAllDoctors();
                    break;
                case 6:
                    system.viewAllPatients();
                    break;
                case 7:
                    system.viewAllAppointments();
                    break;

                case 8:  // FIX: أضفت الـ implementation
                    System.out.print("Patient ID: ");
                    String searchPid = input.nextLine();
                    Patient foundP = system.findPatientById(searchPid);
                    if (foundP != null) foundP.viewPersonalInfo();
                    else System.out.println("Patient not found.");
                    break;

                case 9:  // FIX: أضفت الـ implementation
                    System.out.print("Doctor ID: ");
                    String searchDid = input.nextLine();
                    Doctor foundD = system.findDoctorById(searchDid);
                    if (foundD != null) foundD.viewprofile();
                    else System.out.println("Doctor not found.");
                    break;

                case 10:
                    system.generateReports();
                    break;
                case 11:
                    system.saveData();
                    break;
                case 12:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public static void doctorMenu(HospitalSystem system, Doctor doctor, Scanner input) {
        while (true) {
            System.out.println("\n**** DOCTOR MENU ****");
            System.out.println("1. View Profile");
            System.out.println("2. View Patients");
            System.out.println("3. View Appointments");
            System.out.println("4. Update Appointment Status");
            System.out.println("5. Logout");
            System.out.print("Choose: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    doctor.viewprofile();
                    break;
                case 2:
                    doctor.viewpatients();
                    break;
                case 3:
                    doctor.viewappointments();
                    break;
                case 4:
                    System.out.print("Appointment ID: ");   // FIX: كان println مش print
                    String id = input.nextLine();
                    System.out.print("New Status (Confirmed/Completed/Cancelled): ");
                    String status = input.nextLine();
                    system.updateAppointmentStatus(id, status);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public static void patientMenu(HospitalSystem system, Patient patient, Scanner input) {
        while (true) {   // FIX: كان ناقص while loop فالمنيو بيفتح مرة وبعدين بيرجع للـ main menu
            System.out.println("\n**** PATIENT MENU ****");
            System.out.println("1. View Profile");
            System.out.println("2. View Assigned Doctor");
            System.out.println("3. View Appointments");
            System.out.println("4. Book Appointment");
            System.out.println("5. Cancel Appointment");
            System.out.println("6. Logout");
            System.out.print("Choose: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    patient.viewPersonalInfo();
                    break;
                case 2:
                    patient.viewAssignedDoctor();
                    break;
                case 3:
                    patient.viewAppointments();
                    break;
                case 4:
                    System.out.print("Appointment ID: ");
                    String id = input.nextLine();
                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = input.nextLine();
                    System.out.print("Time (HH:MM): ");
                    String time = input.nextLine();

                    // FIX: كان بيعمل (String) cast على Doctor object → الدكتور بيتجاب من getAssignedDoctor()
                    Doctor assignedDoc = patient.getAssignedDoctor();
                    if (assignedDoc == null) {
                        System.out.println("You are not assigned to a doctor yet.");
                    } else {
                        system.createAppointment(id, patient.getPatientId(),
                                assignedDoc.getDoctorId(), date, time);
                    }
                    break;
                case 5:
                    System.out.print("Appointment ID: ");
                    String aid = input.nextLine();
                    system.cancelAppointment(aid, patient.getPatientId());
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}