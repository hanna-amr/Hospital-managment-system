/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author a
 */
import java.util.ArrayList;
public class DataStore {
    



    public static ArrayList<Patient> patients = new ArrayList<>();
     public static ArrayList<Doctor> doctors = new ArrayList<>();
      public static ArrayList<Appointment> appointments = new java.util.ArrayList<>();

    static ArrayList<Patient> getPatients() {
       // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
   return patients;
    }

//   public ArrayList<Patient> getPatients() {
//    return patients;
//}
      
        public  Doctor findDoctorById(String id) {
        for (Doctor d : doctors) {
            if (d.getDoctorId().equalsIgnoreCase(id)) return d;
        }
        return null;
    }
        
        public static Patient loggedInPatient;
         public static Doctor loggedIndoctor;

}

