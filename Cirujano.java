

import java.util.ArrayList;
import java.util.List;

/**
 * Programación Orientada a Objetos
Laboratorio 3 – Herencia (Hospital)
 * Clase: Cirujano
 * Descripción: especialidad de TrabajadorMedico que modela procedimientos quirúrgicos
 *              con salario calculado por hora de cirugía y bono de riesgo.
 * Fecha de creación: 11/10/2025
 * Última modificación: 11/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */
public class Cirujano extends TrabajadorMedico {

    // Atributos propios
    private List<String> tiposOperaciones; 
    private int horasCirugia;             
    private double tarifaHora;             
    private double bonoRiesgo;             

    
    public Cirujano(String idEmpleado,
                    String nombre,
                    String departamento,
                    int aniosExp,
                    double salarioBase,
                    List<String> tiposOperaciones,
                    int horasCirugia,
                    double tarifaHora,
                    double bonoRiesgo) {
        super(idEmpleado, nombre, departamento, aniosExp, salarioBase);
        setTiposOperaciones(tiposOperaciones);
        setHorasCirugia(horasCirugia);
        setTarifaHora(tarifaHora);
        setBonoRiesgo(bonoRiesgo);
    }

    
    @Override
    public double calcularSalario() {
        return salarioBase + (horasCirugia * tarifaHora) + bonoRiesgo;
    }

    //declara que el cirujano ha realizado n horas adicionales de cirugía
    public void agregarHoras(int n) {
        if (n < 0) throw new IllegalArgumentException("Horas a agregar no pueden ser negativas");
        this.horasCirugia += n;
    }

    //Declara que el cirujano realiza un nuevo tipo de operación.
    public void agregarTipoOperacion(String tipo) {
        if (tipo == null || tipo.isBlank())
            throw new IllegalArgumentException("tipo de operación inválido");
        this.tiposOperaciones.add(tipo);
    }

    
    public List<String> getTiposOperaciones() {
        // devolver copia defensiva
        return new ArrayList<>(tiposOperaciones);
    }
    public void setTiposOperaciones(List<String> tiposOperaciones) {
        if (tiposOperaciones == null) throw new IllegalArgumentException("lista de tipos no puede ser null");
        // guardar copia defensiva
        this.tiposOperaciones = new ArrayList<>(tiposOperaciones);
    }

    public int getHorasCirugia() { return horasCirugia; }
    public void setHorasCirugia(int horasCirugia) {
        if (horasCirugia < 0) throw new IllegalArgumentException("horasCirugia no puede ser negativa");
        this.horasCirugia = horasCirugia;
    }

    public double getTarifaHora() { return tarifaHora; }
    public void setTarifaHora(double tarifaHora) {
        if (tarifaHora < 0) throw new IllegalArgumentException("tarifaHora no puede ser negativa");
        this.tarifaHora = tarifaHora;
    }

    public double getBonoRiesgo() { return bonoRiesgo; }
    public void setBonoRiesgo(double bonoRiesgo) {
        if (bonoRiesgo < 0) throw new IllegalArgumentException("bonoRiesgo no puede ser negativo");
        this.bonoRiesgo = bonoRiesgo;
    }

    @Override
    public String toString() {
        return super.toString()
            + String.format(", horas=%d, tarifaHora=%.2f, bonoRiesgo=%.2f, tipos=%s",
                horasCirugia, tarifaHora, bonoRiesgo, tiposOperaciones);
    }
}
