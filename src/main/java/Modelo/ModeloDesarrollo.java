/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author sebas
 */
public class ModeloDesarrollo {

    private double notaDesarrollo1;
    private double notaDesarrollo2;
    private String finalDesarrollo;

    public ModeloDesarrollo() {
    }

    public ModeloDesarrollo(double notaDesarrollo1, double notaDesarrollo2, String finalDesarrollo) {
        this.notaDesarrollo1 = notaDesarrollo1;
        this.notaDesarrollo2 = notaDesarrollo2;
        this.finalDesarrollo = finalDesarrollo;
    }

    public double getNotaDesarrollo1() {
        return notaDesarrollo1;
    }

    public void setNotaDesarrollo1(double notaDesarrollo1) {
        this.notaDesarrollo1 = notaDesarrollo1;
    }

    public double getNotaDesarrollo2() {
        return notaDesarrollo2;
    }

    public void setNotaDesarrollo2(double notaDesarrollo2) {
        this.notaDesarrollo2 = notaDesarrollo2;
    }

    public String getFinalDesarrollo() {
        return finalDesarrollo;
    }

    public void setFinalDesarrollo(String finalDesarrollo) {
        this.finalDesarrollo = finalDesarrollo;
    }

    //metodo calcular definitiva desarrollo
    public double calcularDefinitivaDesarrollo() {
        double definitivaDesarrollo = (this.notaDesarrollo1 + this.notaDesarrollo2) / 2;
        return definitivaDesarrollo;
    }
    
    
}

