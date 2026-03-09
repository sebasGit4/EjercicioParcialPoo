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
public class ModeloEstudianteTest {
    
    public ModeloEstudianteTest() {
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
    public void testGetCodigo() {
        System.out.println("getCodigo");
        ModeloEstudiante instance = new ModeloEstudiante();
        int expResult = 0;
        int result = instance.getCodigo();
        assertEquals(expResult, result);
    }

    @Test
    public void testSetCodigo() {
        System.out.println("setCodigo");
        int codigo = 0;
        ModeloEstudiante instance = new ModeloEstudiante();
        instance.setCodigo(codigo);
    }

    @Test
    public void testGetNestudiantes() {
        System.out.println("getNestudiantes");
        ModeloEstudiante instance = new ModeloEstudiante();
        int expResult = 0;
        int result = instance.getNestudiantes();
        assertEquals(expResult, result);
    }

    @Test
    public void testSetNestudiantes() {
        System.out.println("setNestudiantes");
        int Nestudiantes = 0;
        ModeloEstudiante instance = new ModeloEstudiante();
        instance.setNestudiantes(Nestudiantes);
    }

    @Test
    public void testGetNombre() {
        System.out.println("getNombre");
        ModeloEstudiante instance = new ModeloEstudiante();
        String expResult = "";
        String result = instance.getNombre();
        assertEquals(expResult, result);
    }

    @Test
    public void testSetNombre() {
        System.out.println("setNombre");
        String nombre = "";
        ModeloEstudiante instance = new ModeloEstudiante();
        instance.setNombre(nombre);
    }

    @Test
    public void testGetNotaDesarrollo1() {
        System.out.println("getNotaDesarrollo1");
        ModeloEstudiante instance = new ModeloEstudiante();
        double expResult = 0.0;
        double result = instance.getNotaDesarrollo1();
        assertEquals(expResult, result, 0);
    }

    @Test
    public void testSetNotaDesarrollo1() {
        System.out.println("setNotaDesarrollo1");
        double notaDesarrollo1 = 0.0;
        ModeloEstudiante instance = new ModeloEstudiante();
        instance.setNotaDesarrollo1(notaDesarrollo1);
    }

    @Test
    public void testGetNotaDesarrollo2() {
        System.out.println("getNotaDesarrollo2");
        ModeloEstudiante instance = new ModeloEstudiante();
        double expResult = 0.0;
        double result = instance.getNotaDesarrollo2();
        assertEquals(expResult, result, 0);
    }

    @Test
    public void testSetNotaDesarrollo2() {
        System.out.println("setNotaDesarrollo2");
        double notaDesarrollo2 = 0.0;
        ModeloEstudiante instance = new ModeloEstudiante();
        instance.setNotaDesarrollo2(notaDesarrollo2);
    }

    @Test
    public void testGetNotaMatematicas() {
        System.out.println("getNotaMatematicas");
        ModeloEstudiante instance = new ModeloEstudiante();
        double expResult = 0.0;
        double result = instance.getNotaMatematicas();
        assertEquals(expResult, result, 0);
    }

    @Test
    public void testSetNotaMatematicas() {
        System.out.println("setNotaMatematicas");
        double notaMatematicas = 0.0;
        ModeloEstudiante instance = new ModeloEstudiante();
        instance.setNotaMatematicas(notaMatematicas);
    }

    @Test
    public void testGetFinalDesarrollo() {
        System.out.println("getFinalDesarrollo");
        ModeloEstudiante instance = new ModeloEstudiante();
        String expResult = "";
        String result = instance.getFinalDesarrollo();
        assertEquals(expResult, result);
    }

    @Test
    public void testSetFinalDesarrollo() {
        System.out.println("setFinalDesarrollo");
        String finalDesarrollo = "";
        ModeloEstudiante instance = new ModeloEstudiante();
        instance.setFinalDesarrollo(finalDesarrollo);
    }

    @Test
    public void testGetFinalMate() {
        System.out.println("getFinalMate");
        ModeloEstudiante instance = new ModeloEstudiante();
        String expResult = "";
        String result = instance.getFinalMate();
        assertEquals(expResult, result);
    }

    @Test
    public void testSetFinalMate() {
        System.out.println("setFinalMate");
        String finalMate = "";
        ModeloEstudiante instance = new ModeloEstudiante();
        instance.setFinalMate(finalMate);
    }

    @Test
    public void testAsignaCodigo() {
        System.out.println("asignaCodigo");
        ModeloEstudiante instance = new ModeloEstudiante();
        long expResult = 0L;
        long result = instance.asignaCodigo();
        assertEquals(expResult, result);
    }

    @Test
    public void testCalcularDefinitiva() {
        System.out.println("calcularDefinitiva");
        ModeloEstudiante instance = new ModeloEstudiante();
        double expResult = 0.0;
        double result = instance.calcularDefinitiva();
        assertEquals(expResult, result, 0);
    }

    @Test
    public void testObtenerAprobacion() {
        System.out.println("obtenerAprobacion");
        ModeloEstudiante instance = new ModeloEstudiante();
        String expResult = "";
        String result = instance.obtenerAprobacion();
        assertEquals(expResult, result);
    }

    @Test
    public void testSuperaNotaLimite() {
        System.out.println("superaNotaLimite");
        double notaLimite = 0.0;
        ModeloEstudiante instance = new ModeloEstudiante();
        boolean expResult = false;
        boolean result = instance.superaNotaLimite(notaLimite);
        assertEquals(expResult, result);
    }

    @Test
    public void testIncrementarNotaDesarrollo() {
        System.out.println("incrementarNotaDesarrollo");
        double cifra = 0.0;
        ModeloEstudiante instance = new ModeloEstudiante();
        instance.incrementarNotaDesarrollo(cifra);
    }
    
}
