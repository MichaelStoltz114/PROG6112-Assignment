/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog6112_prac_assingment;

import java.util.ArrayList;


public class HospitalManager {
    public static final int TOTAL_BEDS = 20;
    public static final int ROWS = 4;
    public static final int COLS = 5;

    private ArrayList<Patient> patients;
    private Bed[] beds;

    public HospitalManager() {
        patients = new ArrayList<>();
        beds = new Bed[TOTAL_BEDS];
        
        for (int i = 0; i < TOTAL_BEDS; i++) {
            String bedNumber = String.format("B%02d", i + 1);
            beds[i] = new Bed(bedNumber);
        }
    }
    
    public boolean registerPatient(Patient patient) {
        if (findPatientById(patient.getPatientId()) != null) {
            return false; // duplicate ID
        }
        patients.add(patient);
        return true;
    }

    public Patient findPatientById(int patientId) {
        for (Patient p : patients) {
            if (p.getPatientId() == patientId) {
                return p;
            }
        }
        return null;
    }
    
     public boolean deletePatient(int patientId) {
        Patient patient = findPatientById(patientId);
        if (patient == null) {
            return false;
        }
        if (patient instanceof Inpatient) {
            Inpatient inpatient = (Inpatient) patient;
            if (inpatient.getBedNumber() != null) {
                releaseBed(inpatient.getBedNumber());
            }
        }
        patients.remove(patient);
        return true;
    }

    public ArrayList<Patient> getAllPatients() {
        return patients;
    }

    public int getTotalPatients() {
        return patients.size();
    }
    
     public void sortBySurname() {
        for (int i = 0; i < patients.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < patients.size(); j++) {
                if (patients.get(j).getLastName().compareToIgnoreCase(
                        patients.get(minIndex).getLastName()) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Patient temp = patients.get(i);
                patients.set(i, patients.get(minIndex));
                patients.set(minIndex, temp);
            }
        }
    }

    public void sortByPatientId() {
        for (int i = 0; i < patients.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < patients.size(); j++) {
                if (patients.get(j).getPatientId() < patients.get(minIndex).getPatientId()) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Patient temp = patients.get(i);
                patients.set(i, patients.get(minIndex));
                patients.set(minIndex, temp);
            }
        }
    }
    
    public String allocateBed(Inpatient patient) {
        for (Bed bed : beds) {
            if (!bed.isOccupied()) {
                bed.allocate(patient);
                return bed.getBedNumber();
            }
        }
        return null; // no beds available
    }

    public boolean releaseBed(String bedNumber) {
        Bed bed = findBed(bedNumber);
        if (bed == null || !bed.isOccupied()) {
            return false;
        }
        bed.release();
        return true;
    }

    private Bed findBed(String bedNumber) {
        for (Bed bed : beds) {
            if (bed.getBedNumber().equalsIgnoreCase(bedNumber)) {
                return bed;
            }
        }
        return null;
    }

    public boolean isFull() {
        return getAvailableBeds().isEmpty();
    }

    public void displayWardLayout() {
        for (int row = 0; row < ROWS; row++) {
            StringBuilder line = new StringBuilder();
            for (int col = 0; col < COLS; col++) {
                int index = row * COLS + col;
                line.append(beds[index].getBedNumber());
                line.append(beds[index].isOccupied() ? "[X] " : "[ ] ");
            }
            System.out.println(line.toString().trim());
        }
    }

    public ArrayList<Bed> getAvailableBeds() {
        ArrayList<Bed> available = new ArrayList<>();
        for (Bed bed : beds) {
            if (!bed.isOccupied()) {
                available.add(bed);
            }
        }
        return available;
    }

    public ArrayList<Bed> getOccupiedBeds() {
        ArrayList<Bed> occupiedList = new ArrayList<>();
        for (Bed bed : beds) {
            if (bed.isOccupied()) {
                occupiedList.add(bed);
            }
        }
        return occupiedList;
    }


    public double getOccupancyPercentage() {
        return (getOccupiedBeds().size() * 100.0) / TOTAL_BEDS;
    }
}
    

    
