/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package Controlador;
/**
 *
 * @author sebas
 */

import Modelo.ModeloEstudiante;
import Modelo.ModeloOrdenador;
import Vista.Vista;

public class Parcial1 {

    public static void main(String[] args) {
        //instanciar
        Vista vista = new Vista();
        ModeloOrdenador ordenador = new ModeloOrdenador();

        int cantidadEstudiantes = vista.pedirCantidadEstudiantes();
        ModeloEstudiante[] estudiantes = new ModeloEstudiante[cantidadEstudiantes];

        // Registrar estudiantes
        for (int i = 0; i < cantidadEstudiantes; i++) {
            ModeloEstudiante estudiante = new ModeloEstudiante();

            int codigoGenerado = 21001 + i;
            estudiante.setCodigo(codigoGenerado);

            String nombre = vista.pedirNombre();
            double notaSoftware = vista.pedirNotaSoftware();
            double notaHardware = vista.pedirNotaHardware();
            double notaMatematicas = vista.pedirNotaMatematicas();

            estudiante.setNombre(nombre);
            estudiante.setNotaDesarrollo1(notaSoftware);
            estudiante.setNotaDesarrollo2(notaHardware);
            estudiante.setNotaMatematicas(notaMatematicas);

            estudiantes[i] = estudiante;
            vista.mostrarCodigo(codigoGenerado);
        }

        // Ordenar por definitiva ascendente
        ordenador.ordenarPorDefinitiva(estudiantes);

        // Desplegar toda la información
        vista.mostrarEncabezadoListado(cantidadEstudiantes); 
        for (int i = 0; i < estudiantes.length; i++) { //contador que recorre todas las posiciones del arreglo una por una
            if (estudiantes[i] != null) {
                vista.desplegarInformacion(estudiantes[i]); //llama al println una vez por cada estudiante
            }
        }

        // Filtrar por nota límite
        double notaLimite = vista.pedirNotaLimite();
        vista.mostrarFiltro(notaLimite);
        for (int i = 0; i < estudiantes.length; i++) {
            if (estudiantes[i] != null && estudiantes[i].superaNotaLimite(notaLimite)) {
                                        // "si su definitiva supera la nota límite" :                                
                                        //  retorna true, entra al if, lo muestra
                                        //  retorna false, no entra, lo ignora
                vista.mostrarEstudianteFiltrado(estudiantes[i]);
            }
        }

        // Incrementar nota de desarrollo
        double cifra = vista.pedirCifraIncremento();
        for (int i = 0; i < estudiantes.length; i++) {
            if (estudiantes[i] != null) {
                estudiantes[i].incrementarNotaDesarrollo(cifra);
            }
        }
        vista.mostrarMensaje("Notas de desarrollo incrementadas correctamente.");
        
    // Modificar la nota de un estudiante
    int codigoModificar = vista.pedirCodigoModificar();
    boolean encontrado = false;

    for (int i = 0; i< estudiantes.length ; i++) {
    if (estudiantes[i] != null && estudiantes[i].getCodigo() == codigoModificar) {
                   // el codigo guardado en este estudiante  == el codigo que escribio el usuario

            vista.mostrarMenuModificar();
            int opcion = vista.leerOpcion(); 

            if (opcion == 1) {
                double nuevaNota = vista.pedirNotaSoftware(); // le pide al usuario la nueva nota
                estudiantes[i].setNotaDesarrollo1(nuevaNota); // la guarda en el estudiante encontrado
            } else if (opcion == 2) {
                double nuevaNota = vista.pedirNotaHardware();
                estudiantes[i].setNotaDesarrollo2(nuevaNota);
            } else if (opcion == 3) {
                double nuevaNota = vista.pedirNotaMatematicas();
                estudiantes[i].setNotaMatematicas(nuevaNota);
            }

            encontrado = true;
            vista.mostrarMensaje("Nota modificada exitosamente.");
            break;
        }
    }

    if (encontrado == false) {
    vista.mostrarMensaje("No se encontro estudiante con ese codigo.");
    }
    }
}

