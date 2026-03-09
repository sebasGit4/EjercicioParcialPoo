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
public class ModeloMatematicasTest {
    
    public ModeloMatematicasTest() {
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
    public void testGetNotaMatematicas() {
        System.out.println("getNotaMatematicas");
        ModeloMatematicas instance = new ModeloMatematicas();
        double expResult = 0.0;
        double result = instance.getNotaMatematicas();
        assertEquals(expResult, result, 0);
    }

    @Test
    public void testSetNotaMatematicas() {
        System.out.println("setNotaMatematicas");
        double notaMatematicas = 0.0;
        ModeloMatematicas instance = new ModeloMatematicas();
        instance.setNotaMatematicas(notaMatematicas);
    }

    @Test
    public void testGetFinalMate() {
        System.out.println("getFinalMate");
        ModeloMatematicas instance = new ModeloMatematicas();
        String expResult = "";
        String result = instance.getFinalMate();
        assertEquals(expResult, result);
    }

    @Test
    public void testSetFinalMate() {
        System.out.println("setFinalMate");
        String finalMate = "";
        ModeloMatematicas instance = new ModeloMatematicas();
        instance.setFinalMate(finalMate);
    }

    @Test
    public void testCalcularDefinitivaMatematicas() {
        System.out.println("calcularDefinitivaMatematicas");
        ModeloMatematicas instance = new ModeloMatematicas();
        double expResult = 0.0;
        double result = instance.calcularDefinitivaMatematicas();
        assertEquals(expResult, result, 0);
    }
    
}
