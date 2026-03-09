/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package Modelo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author sebas
 */
public class ModeloDesarrolloTest {
    
    public ModeloDesarrolloTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    @Test
    public void testGetNotaDesarrollo1() {
        System.out.println("getNotaDesarrollo1");
        ModeloDesarrollo instance = new ModeloDesarrollo();
        double expResult = 0.0;
        double result = instance.getNotaDesarrollo1();
        assertEquals(expResult, result, 0);
    }

    @Test
    public void testSetNotaDesarrollo1() {
        System.out.println("setNotaDesarrollo1");
        double notaDesarrollo1 = 0.0;
        ModeloDesarrollo instance = new ModeloDesarrollo();
        instance.setNotaDesarrollo1(notaDesarrollo1);
    }

    @Test
    public void testGetNotaDesarrollo2() {
        System.out.println("getNotaDesarrollo2");
        ModeloDesarrollo instance = new ModeloDesarrollo();
        double expResult = 0.0;
        double result = instance.getNotaDesarrollo2();
        assertEquals(expResult, result, 0);
    }

    @Test
    public void testSetNotaDesarrollo2() {
        System.out.println("setNotaDesarrollo2");
        double notaDesarrollo2 = 0.0;
        ModeloDesarrollo instance = new ModeloDesarrollo();
        instance.setNotaDesarrollo2(notaDesarrollo2);
    }

    @Test
    public void testGetFinalDesarrollo() {
        System.out.println("getFinalDesarrollo");
        ModeloDesarrollo instance = new ModeloDesarrollo();
        String expResult = "";
        String result = instance.getFinalDesarrollo();
        assertEquals(expResult, result);
    }

    @Test
    public void testSetFinalDesarrollo() {
        System.out.println("setFinalDesarrollo");
        String finalDesarrollo = "";
        ModeloDesarrollo instance = new ModeloDesarrollo();
        instance.setFinalDesarrollo(finalDesarrollo);
    }

    @Test
    public void testCalcularDefinitivaDesarrollo() {
        System.out.println("calcularDefinitivaDesarrollo");
        ModeloDesarrollo instance = new ModeloDesarrollo();
        double expResult = 0.0;
        double result = instance.calcularDefinitivaDesarrollo();
        assertEquals(expResult, result, 0);
    }
    
}
