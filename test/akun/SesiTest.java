/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package akun;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author PC
 */
public class SesiTest {
    
    public SesiTest() {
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
     * Test of getUsername method, of class Sesi.
     */
    @Test
    public void testGetUsername() {
        System.out.println("getUsername");
        Sesi instance = null;
        String expResult = "";
        String result = instance.getUsername();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getNama method, of class Sesi.
     */
    @Test
    public void testGetNama() {
        System.out.println("getNama");
        Sesi instance = null;
        String expResult = "";
        String result = instance.getNama();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getPeran method, of class Sesi.
     */
    @Test
    public void testGetPeran() {
        System.out.println("getPeran");
        Sesi instance = null;
        String expResult = "";
        String result = instance.getPeran();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of isAdmin method, of class Sesi.
     */
    @Test
    public void testIsAdmin() {
        System.out.println("isAdmin");
        Sesi instance = null;
        boolean expResult = false;
        boolean result = instance.isAdmin();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of bolehTambahBarang method, of class Sesi.
     */
    @Test
    public void testBolehTambahBarang() {
        System.out.println("bolehTambahBarang");
        Sesi instance = null;
        boolean expResult = false;
        boolean result = instance.bolehTambahBarang();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
