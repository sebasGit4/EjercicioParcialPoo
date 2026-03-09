/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author sebas
 */
public class ModeloMatematicas {
    private double notaMatematicas;
    private String finalMate;

    public ModeloMatematicas() {
    }

    public ModeloMatematicas(double notaMatematicas, String finalMate) {
        this.notaMatematicas = notaMatematicas;
        this.finalMate = finalMate;
    }

    public double getNotaMatematicas() {
        return notaMatematicas;
    }

    public void setNotaMatematicas(double notaMatematicas) {
        this.notaMatematicas = notaMatematicas;
    }

    public String getFinalMate() {
        return finalMate;
    }

    public void setFinalMate(String finalMate) {
        this.finalMate = finalMate;
    }
    
    //metodo calcular definitiva matematicas
    public double calcularDefinitivaMatematicas() {
        double notaMate = this.notaMatematicas;
        return notaMate;
    }
    
    
}

