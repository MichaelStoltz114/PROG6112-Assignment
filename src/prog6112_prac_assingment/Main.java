/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog6112_prac_assingment;

import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    
     private static Scanner scanner = new Scanner(System.in);
    private static HospitalManager manager = new HospitalManager();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: registerPatient(); break;
                case 2: searchPatient(); break;
                case 3: updatePatient(); break;
                case 4: deletePatient(); break;
                case 5: displayAllPatients(); break;
                case 6: allocateBed(); break;
                case 7: releaseBed(); break;
                case 8: manager.displayWardLayout(); break;
                case 9: displayBeds(manager.getAvailableBeds(), "Available Beds"); break;
                case 10: displayBeds(manager.getOccupiedBeds(), "Occupied Beds"); break;
                case 11: displayReports(); break;
                case 0: running = false; System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice, please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n== MediCare Hospital Patient Admission System ==");
        System.out.println("1.  Register a new patient");
        System.out.println("2.  Search for a patient");
        System.out.println("3.  Update patient details");
        System.out.println("4.  Delete a patient");
        System.out.println("5.  Display all patients");
        System.out.println("6.  Allocate a bed");
        System.out.println("7.  Release a bed");
        System.out.println("8.  Display ward layout");
        System.out.println("9.  Display available beds");
        System.out.println("10. Display occupied beds");
        System.out.println("11. Display reports");
        System.out.println("0.  Exit");
    }
    
      private static void registerPatient() {
        int id = readInt("Patient ID: ");
        if (manager.findPatientById(id) != null) {
            System.out.println("Error: a patient with that ID already exists.");
            return;
        }
        String firstName = readString("First Name: ");
        String lastName = readString("Last Name: ");
        int age = readInt("Age: ");
        String gender = readString("Gender: ");
        String condition = readString("Medical Condition: ");
        PatientCategory category = readCategory();

        Patient patient;
        if (category == PatientCategory.INPATIENT) {
            int wardNumber = readInt("Ward Number: ");
            patient = new Inpatient(id, firstName, lastName, age, gender, condition, wardNumber);
        } else {
            patient = new Patient(id, firstName, lastName, age, gender, condition, category);
        }

        boolean success = manager.registerPatient(patient);
        System.out.println(success ? "Patient registered successfully." : "Registration failed.");
    }

    private static void searchPatient() {
        int id = readInt("Enter Patient ID to search: ");
        Patient patient = manager.findPatientById(id);
        if (patient == null) {
            System.out.println("No patient found with that ID.");
        } else {
            patient.displayDetails();
        }
    }

    private static void updatePatient() {
        int id = readInt("Enter Patient ID to update: ");
        Patient patient = manager.findPatientById(id);
        if (patient == null) {
            System.out.println("No patient found with that ID.");
            return;
        }
        patient.setFirstName(readString("New First Name: "));
        patient.setLastName(readString("New Last Name: "));
        patient.setAge(readInt("New Age: "));
        patient.setGender(readString("New Gender: "));
        patient.setMedicalCondition(readString("New Medical Condition: "));
        System.out.println("Patient updated successfully.");
    }

    private static void deletePatient() {
        int id = readInt("Enter Patient ID to delete: ");
        boolean success = manager.deletePatient(id);
        System.out.println(success ? "Patient deleted successfully." : "No patient found with that ID.");
    }

    private static void displayAllPatients() {
        ArrayList<Patient> all = manager.getAllPatients();
        if (all.isEmpty()) {
            System.out.println("No patients registered yet.");
            return;
        }
        for (Patient p : all) {
            p.displayDetails();
            System.out.println("---");
        }
    }

    private static void allocateBed() {
        int id = readInt("Enter Inpatient's Patient ID: ");
        Patient patient = manager.findPatientById(id);
        if (patient == null) {
            System.out.println("No patient found with that ID.");
            return;
        }
        if (!(patient instanceof Inpatient)) {
            System.out.println("Only Inpatients can be allocated a bed.");
            return;
        }
        Inpatient inpatient = (Inpatient) patient;
        if (inpatient.getBedNumber() != null) {
            System.out.println("This patient already has a bed allocated: " + inpatient.getBedNumber());
            return;
        }
        String bedNumber = manager.allocateBed(inpatient);
        if (bedNumber == null) {
            System.out.println("No beds available. Ward is full.");
        } else {
            System.out.println("Bed " + bedNumber + " allocated to " + inpatient.getFirstName());
        }
    }

    private static void releaseBed() {
        String bedNumber = readString("Enter Bed Number to release : ");
        boolean success = manager.releaseBed(bedNumber);
        System.out.println(success ? "Bed released successfully." : "Bed not found or already available.");
    }

    private static void displayBeds(ArrayList<Bed> beds, String title) {
        System.out.println("\n--- " + title + " ---");
        if (beds.isEmpty()) {
            System.out.println("None.");
        }
        for (Bed b : beds) {
            System.out.println(b);
        }
    }

    private static void displayReports() {
        System.out.println("\n--- Ward Reports ---");
        System.out.println("Total registered patients: " + manager.getTotalPatients());
        System.out.println("Total occupied beds: " + manager.getOccupiedBeds().size());
        System.out.println("Total available beds: " + manager.getAvailableBeds().size());
        System.out.printf("Ward occupancy: %.1f%%\n", manager.getOccupancyPercentage());
    }
    
     private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline
        return value;
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static PatientCategory readCategory() {
        System.out.println("Category: 1) Inpatient  2) Outpatient  3) Emergency");
        int choice = readInt("Choose category: ");
        switch (choice) {
            case 1: return PatientCategory.INPATIENT;
            case 2: return PatientCategory.OUTPATIENT;
            case 3: return PatientCategory.EMERGENCY;
            default:
                System.out.println("Invalid choice, defaulting to Outpatient.");
                return PatientCategory.OUTPATIENT;
        }
    }
}
    

