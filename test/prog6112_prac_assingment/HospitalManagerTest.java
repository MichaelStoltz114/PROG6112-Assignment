/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package prog6112_prac_assingment;

import java.util.ArrayList;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Intel Ultra
 */
public class HospitalManagerTest {
    
    public HospitalManagerTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of registerPatient method, of class HospitalManager.
     */
    @Test
    public void testRegisterPatient() {
        System.out.println("registerPatient");
        Patient patient = null;
        HospitalManager instance = new HospitalManager();
        boolean expResult = false;
        boolean result = instance.registerPatient(patient);
        assertEquals(expResult, result);
    }

    /**
     * Test of findPatientById method, of class HospitalManager.
     */
    @Test
    public void testFindPatientById() {
        System.out.println("findPatientById");
        int patientId = 0;
        HospitalManager instance = new HospitalManager();
        Patient expResult = null;
        Patient result = instance.findPatientById(patientId);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of deletePatient method, of class HospitalManager.
     */
    @Test
    public void testDeletePatient() {
        System.out.println("deletePatient");
        int patientId = 0;
        HospitalManager instance = new HospitalManager();
        boolean expResult = false;
        boolean result = instance.deletePatient(patientId);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of getAllPatients method, of class HospitalManager.
     */
    @Test
    public void testGetAllPatients() {
        System.out.println("getAllPatients");
        HospitalManager instance = new HospitalManager();
        ArrayList<Patient> expResult = null;
        ArrayList<Patient> result = instance.getAllPatients();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of getTotalPatients method, of class HospitalManager.
     */
    @Test
    public void testGetTotalPatients() {
        System.out.println("getTotalPatients");
        HospitalManager instance = new HospitalManager();
        int expResult = 0;
        int result = instance.getTotalPatients();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of sortBySurname method, of class HospitalManager.
     */
    @Test
    public void testSortBySurname() {
        System.out.println("sortBySurname");
        HospitalManager instance = new HospitalManager();
        instance.sortBySurname();
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of sortByPatientId method, of class HospitalManager.
     */
    @Test
    public void testSortByPatientId() {
        System.out.println("sortByPatientId");
        HospitalManager instance = new HospitalManager();
        instance.sortByPatientId();
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of allocateBed method, of class HospitalManager.
     */
    @Test
    public void testAllocateBed() {
        System.out.println("allocateBed");
        Inpatient patient = null;
        HospitalManager instance = new HospitalManager();
        String expResult = "";
        String result = instance.allocateBed(patient);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of releaseBed method, of class HospitalManager.
     */
    @Test
    public void testReleaseBed() {
        System.out.println("releaseBed");
        String bedNumber = "";
        HospitalManager instance = new HospitalManager();
        boolean expResult = false;
        boolean result = instance.releaseBed(bedNumber);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of isFull method, of class HospitalManager.
     */
    @Test
    public void testIsFull() {
        System.out.println("isFull");
        HospitalManager instance = new HospitalManager();
        boolean expResult = false;
        boolean result = instance.isFull();
        assertEquals(expResult, result);
    }

    /**
     * Test of displayWardLayout method, of class HospitalManager.
     */
    @Test
    public void testDisplayWardLayout() {
        System.out.println("displayWardLayout");
        HospitalManager instance = new HospitalManager();
        instance.displayWardLayout();
    }

    /**
     * Test of getAvailableBeds method, of class HospitalManager.
     */
    @Test
    public void testGetAvailableBeds() {
        System.out.println("getAvailableBeds");
        HospitalManager instance = new HospitalManager();
        ArrayList<Bed> expResult = null;
        ArrayList<Bed> result = instance.getAvailableBeds();
        assertEquals(expResult, result);
    }

    /**
     * Test of getOccupiedBeds method, of class HospitalManager.
     */
    @Test
    public void testGetOccupiedBeds() {
        System.out.println("getOccupiedBeds");
        HospitalManager instance = new HospitalManager();
        ArrayList<Bed> expResult = null;
        ArrayList<Bed> result = instance.getOccupiedBeds();
        assertEquals(expResult, result);
    }

    /**
     * Test of getOccupancyPercentage method, of class HospitalManager.
     */
    @Test
    public void testGetOccupancyPercentage() {
        System.out.println("getOccupancyPercentage");
        HospitalManager instance = new HospitalManager();
        double expResult = 0.0;
        double result = instance.getOccupancyPercentage();
        assertEquals(expResult, result, 0);
    }
    
}
