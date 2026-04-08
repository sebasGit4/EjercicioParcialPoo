/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author sebas
 */
//herencia
public class ModeloEstudiantePosgrado extends ModeloEstudiante {
    // atributo adicional exclusivo de posgrado

    private double coeficienteInvestigacion;

    public ModeloEstudiantePosgrado() {
        super(); // llamar al constructor del padre
    }

    public double getCoeficienteInvestigacion() {
        return coeficienteInvestigacion;
    }

    public void setCoeficienteInvestigacion(double c) {
        this.coeficienteInvestigacion = c;
    }
    
    // Polimorfismo que sobreescribe calcularDefinitiva con formula diferente para posgrado
    @Override
    public double calcularDefinitiva() {
        double baseNormal = super.calcularDefinitiva(); // reutiliza la formula del padre
        return Math.min(baseNormal + (coeficienteInvestigacion * 0.1), 5.0); // suma bonus de investigacion
    }

    // Polimorfismo que sobreescribe la etiqueta del tipo
    @Override
    public String getTipoEstudiante() {
        return "Posgrado";
    }
}
