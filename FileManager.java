

import java.util.*;
import java.io.*;

public class FileManager {

    // ======== LOW-LEVEL FILE OPERATIONS ========

    public static List<String> readFile(String fileName) {
        List<String> data = new ArrayList<>();
        try {
            File file = new File(fileName);
            if (!file.exists()) {
                file.createNewFile();
                return data;
            }
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (!line.isEmpty()) {
                    data.add(line);
                }
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error reading file: " + fileName);
        }
        return data;
    }

    public static void writeFile(String fileName, List<String> data) {
        try {
            FileWriter writer = new FileWriter(fileName);
            for (String line : data) {
                writer.write(line + "\n");
            }
            writer.close();
        } catch (Exception e) {
            System.out.println("Error writing file: " + fileName);
        }
    }

    public static void appendToFile(String fileName, String line) {
        try {
            FileWriter writer = new FileWriter(fileName, true);
            writer.write(line + "\n");
            writer.close();
        } catch (Exception e) {
            System.out.println("Error appending to file: " + fileName);
        }
    }

    public static void updateLine(String fileName, String oldLine, String newLine) {
        try {
            List<String> data = readFile(fileName);
            for (int i = 0; i < data.size(); i++) {
                if (data.get(i).equals(oldLine)) {
                    data.set(i, newLine);
                    break;
                }
            }
            writeFile(fileName, data);
            System.out.println("Data updated.");
        } catch (Exception e) {
            System.out.println("Error updating file: " + fileName);
        }
    }

    public static void deleteLine(String fileName, String targetLine) {
        try {
            List<String> data = readFile(fileName);
            data.removeIf(line -> line.equals(targetLine));
            writeFile(fileName, data);
            System.out.println("Deleted: " + targetLine);
        } catch (Exception e) {
            System.out.println("Error deleting from file: " + fileName);
        }
    }

    // ======== LOAD METHODS (FIX: were throwing UnsupportedOperationException) ========

    // Format: D001,Dr Mona,monaUser,pass123,01012345678,Cardiology,Heart Department
    public List<Doctor> loadDoctors() {
        List<Doctor> result = new ArrayList<>();
        List<String> lines  = readFile("doctors.txt");
        for (String line : lines) {
            try {
                String[] p = line.split(",");
                // id, name, username, password, phone, specialization, department
                Doctor d = new Doctor(p[5], p[6], p[1], p[2], p[3], p[4], p[0]);
                result.add(d);
            } catch (Exception e) {
                System.out.println("Skipping bad doctor line: " + line);
            }
        }
        return result;
    }

    // Format: P001,Ahmed Ali,ahmedUser,pass123,20,Male,01098765432,D001
    public List<Patient> loadPatients(List<Doctor> doctors) {
        List<Patient> result = new ArrayList<>();
        List<String>  lines  = readFile("patients.txt");
        for (String line : lines) {
            try {
                String[] p = line.split(",");
                Patient patient = new Patient(p[0], p[1], p[2], p[3],
                        Integer.parseInt(p[4]), p[5], p[6]);

                // Link assigned doctor if exists
                if (p.length > 7 && !p[7].equalsIgnoreCase("None")) {
                    for (Doctor d : doctors) {
                        if (d.getDoctorId().equalsIgnoreCase(p[7])) {
                            patient.setAssignedDoctor(d);
                            d.addPatient(patient);
                            break;
                        }
                    }
                }
                result.add(patient);
            } catch (Exception e) {
                System.out.println("Skipping bad patient line: " + line);
            }
        }
        return result;
    }

    // Format: A001,P001,D001,2026-05-15,10:30,Confirmed
    public List<Appointment> loadAppointments(List<Doctor> doctors, List<Patient> patients) {
        List<Appointment> result = new ArrayList<>();
        List<String>      lines  = readFile("appointments.txt");
        for (String line : lines) {
            try {
                String[] p = line.split(",");
                Appointment a = new Appointment(p[0], p[1], p[2], p[3], p[4], p[5]);

                // Link to doctor and patient objects
                for (Doctor d : doctors) {
                    if (d.getDoctorId().equalsIgnoreCase(p[2])) {
                        d.addAppointment(a);
                        break;
                    }
                }
                for (Patient pt : patients) {
                    if (pt.getPatientId().equalsIgnoreCase(p[1])) {
                        pt.addAppointment(a);
                        break;
                    }
                }
                result.add(a);
            } catch (Exception e) {
                System.out.println("Skipping bad appointment line: " + line);
            }
        }
        return result;
    }

    // ======== SAVE METHODS (FIX: were throwing UnsupportedOperationException) ========

    public void saveDoctors(List<Doctor> doctors) {
        List<String> lines = new ArrayList<>();
        for (Doctor d : doctors) {
            lines.add(d.toString());
        }
        writeFile("doctors.txt", lines);
    }

    public void savePatients(List<Patient> patients) {
        List<String> lines = new ArrayList<>();
        for (Patient p : patients) {
            lines.add(p.toString());
        }
        writeFile("patients.txt", lines);
    }

    public void saveAppointments(List<Appointment> appointments) {
        List<String> lines = new ArrayList<>();
        for (Appointment a : appointments) {
            lines.add(a.toString());
        }
        writeFile("appointments.txt", lines);
    }
}