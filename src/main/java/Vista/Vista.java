/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author sebas
 */
import java.util.Scanner;
import Modelo.ModeloEstudiante;

public class Vista {

    private Scanner scanner;

    public Vista() {
        scanner = new Scanner(System.in);
    }

//pedir cantidad de estudiantes
public int pedirCantidadEstudiantes() {
        System.out.println("¿Cuantos estudiantes desea registrar?");
        return scanner.nextInt ();
    }

    public String pedirNombre() {
        System.out.println("Ingrese el nombre del estudiante: ");
        scanner.nextLine();
        return scanner.nextLine();
    }

    public double pedirNotaSoftware() {
        System.out.println("Ingrese la nota de Software (0 - 5):");
        double nota = scanner.nextDouble();
        if (nota < 0 || nota > 5) {
            System.out.println("La nota deberia estar entre 0 y 5");
        }
        return nota;
    }

    public double pedirNotaHardware() {
        System.out.println("Ingrese la nota de Hardware (0 - 5):");
        double nota = scanner.nextDouble();
        if (nota < 0 || nota > 5) {
            System.out.println("La nota deberia estar entre 0 y 5");
        }
        return nota;
    }

    public double pedirNotaMatematicas() {
        System.out.println("Ingrese la nota de Matematicas (0 - 5):");
        double nota = scanner.nextDouble();
        if (nota < 0 || nota > 5) {
            System.out.println("La nota deberia estar entre 0 y 5");
        }
        return nota;
    }

    public void mostrarCodigo(int codigo) {
        System.out.println("==========================================");
        System.out.println(" Estudiante registrado con codigo: " + codigo);
        System.out.println("==========================================");
    }

    // Mostrar encabezado
    public void mostrarEncabezadoListado(int total) {
        System.out.println("═══════════════════════════════════════════════════════════════════════");
        System.out.println("    LISTADO DE ESTUDIANTES   ");
        System.out.println("    Total registrados: " + total);
        System.out.println("═══════════════════════════════════════════════════════════════════════");
    }

    //desplegar informacion
    public void desplegarInformacion(ModeloEstudiante estudiante) {
        System.out.println(estudiante.getNombre() + " | Codigo: " + estudiante.getCodigo() + " | Software: " + estudiante.getNotaDesarrollo1() + " | Hardware: " + estudiante.getNotaDesarrollo2() + " | Matematicas: " + estudiante.getNotaMatematicas() + " | Definitiva: " + estudiante.calcularDefinitiva() + " | Estado: " + estudiante.obtenerAprobacion());
    }

    public double pedirNotaLimite() {
        System.out.println("Ingrese la nota limite (0.0 - 5.0):");
        return scanner.nextDouble();
    }

    public void mostrarFiltro(double notaLimite) {
        System.out.println(" Estudiantes con definitiva superior a " + notaLimite);
    }

    public void mostrarEstudianteFiltrado(ModeloEstudiante estudiante) {
        System.out.println(estudiante.getNombre() + " | Codigo: " + estudiante.getCodigo() + " | Definitiva: " + estudiante.calcularDefinitiva());
    }

    public double pedirCifraIncremento() {
        double cifra;
        do {
            System.out.println("Ingrese la cifra de incremento (0.0 - 0.5):");
            cifra = scanner.nextDouble();
            if (cifra < 0.0 || cifra > 0.5) {
                System.out.println("La cifra debe estar entre 0.0 y 0.5");
            }
        } while (cifra < 0.0 || cifra > 0.5);
        return cifra;
    }

    public int pedirCodigoModificar() {
        System.out.println("Ingrese el codigo del estudiante a modificar una de las notas:");
        return scanner.nextInt();
    }

    public void mostrarMenuModificar() {
        System.out.println("¿Que nota desea modificar?");
        System.out.println("1. Software");
        System.out.println("2. Hardware");
        System.out.println("3. Matematicas");
        System.out.print("Escriba el numero de la elejida: ");
    }

    public int leerOpcion() {
        return scanner.nextInt();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

}
