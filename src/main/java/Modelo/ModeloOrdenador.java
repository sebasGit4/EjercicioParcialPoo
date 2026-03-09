/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author sebas
 */
import Modelo.ModeloEstudiante;  
public class ModeloOrdenador {
    //ordenar estudiantes por definitiva ascendente
    public void ordenarPorDefinitiva(ModeloEstudiante[] estudiantes) {
        for (int i = 0; i < estudiantes.length - 1; i++) { //cuantas vueltas va a dar (el tamaño de estudiantes -1)
            for (int j = 0; j < estudiantes.length - 1 - i; j++) { //ordenar (intercambiar) los datos con el condicional dentro del for
                if (estudiantes[j] != null && estudiantes[j + 1] != null) {
             
                    if (estudiantes[j].calcularDefinitiva() > estudiantes[j + 1].calcularDefinitiva()) {
                        //                  numero actual   > numero siguiente (j + 1)
                        // SI numero actual es mayor que numero siguiente entonces intercambia las posiciones
                        
                        ModeloEstudiante temp = estudiantes[j]; // temp = numero actual
                        estudiantes[j] = estudiantes[j + 1]; // al numero actual le agregamos el valor del numero siguiente
                        estudiantes[j + 1] = temp; // decir que el numero siguiente es igual al numero actual dentro de temp
                    }
                }
            }
        }
    }
}

