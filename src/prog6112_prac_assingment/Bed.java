/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prog6112_prac_assingment;


public class Bed {
    private String bedNumber;
    private boolean occupied;
    private Inpatient occupant;
    
    public Bed(String bedNumber) {
        this.bedNumber = bedNumber;
        this.occupied = false;
        this.occupant = null;
    }
    
      public String getBedNumber() {
        return bedNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public Inpatient getOccupant() {
        return occupant;
    }
    
     public boolean allocate(Inpatient patient) {
        if (occupied) {
            return false;
        }
        this.occupant = patient;
        this.occupied = true;
        patient.setBedNumber(bedNumber);
        return true;
    }
     
     public void release() {
        if (occupant != null) {
            occupant.setBedNumber(null);
        }
        this.occupant = null;
        this.occupied = false;
    }

    @Override
    public String toString() {
        if (occupied) {
            return bedNumber + " [Occupied - " + occupant.getFirstName() + " " + occupant.getLastName() + "]";
        } else {
            return bedNumber + " [Available]";
        }
    }
} 
