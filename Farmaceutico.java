/**
 * Programación Orientada a Objetos
 * Laboratorio 3 – Herencia (Hospital)
 * Clase: Farmaceutico
 * Descripción: especialidad de TrabajadorMedico encargada de prescripciones;
 *              salario calculado por prescripción emitida con control opcional
 *              de fármacos controlados y límite diario.
 * Fecha de creación: 11/10/2025
 * Última modificación: 11/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */
public class Farmaceutico extends TrabajadorMedico {

    private int limitePrescripcionesDia;   
    private boolean licenciaControlados;   
    private int prescripcionesEmitidas;    
    private double tarifaPorPrescripcion;  

    public Farmaceutico(String idEmpleado,
                        String nombre,
                        String departamento,
                        int aniosExp,
                        double salarioBase,
                        int limitePrescripcionesDia,
                        boolean licenciaControlados,
                        int prescripcionesEmitidas,
                        double tarifaPorPrescripcion) {
        super(idEmpleado, nombre, departamento, aniosExp, salarioBase);
        setLimitePrescripcionesDia(limitePrescripcionesDia);
        setLicenciaControlados(licenciaControlados);
        setPrescripcionesEmitidas(prescripcionesEmitidas);
        setTarifaPorPrescripcion(tarifaPorPrescripcion);
    }

    
    @Override
    public double calcularSalario() {
        return salarioBase + (prescripcionesEmitidas * tarifaPorPrescripcion);
    }

    
    // Emite una prescripción y valida límites y licencias.
    public void emitirPrescripcion(boolean esControlado) {
        if (esControlado && !licenciaControlados) {
            throw new IllegalStateException("No cuenta con licencia para fármacos controlados");
        }
        if (limitePrescripcionesDia > 0 && prescripcionesEmitidas + 1 > limitePrescripcionesDia) {
            throw new IllegalStateException("Se supera el límite diario de prescripciones");
        }
        prescripcionesEmitidas += 1;
    }

    //Agrega varias prescripciones (todas del mismo tipo de control).
    public void agregarPrescripciones(boolean esControlado, int cantidad) {
        if (cantidad < 0) throw new IllegalArgumentException("cantidad no puede ser negativa");
        if (esControlado && !licenciaControlados) {
            throw new IllegalStateException("No cuenta con licencia para fármacos controlados");
        }
        if (limitePrescripcionesDia > 0 && prescripcionesEmitidas + cantidad > limitePrescripcionesDia) {
            throw new IllegalStateException("Se supera el límite diario de prescripciones");
        }
        prescripcionesEmitidas += cantidad;
    }

  
    public int getLimitePrescripcionesDia() { return limitePrescripcionesDia; }
    public void setLimitePrescripcionesDia(int limitePrescripcionesDia) {
        if (limitePrescripcionesDia < 0)
            throw new IllegalArgumentException("limitePrescripcionesDia no puede ser negativo");
        this.limitePrescripcionesDia = limitePrescripcionesDia;
    }

    public boolean isLicenciaControlados() { return licenciaControlados; }
    public void setLicenciaControlados(boolean licenciaControlados) {
        this.licenciaControlados = licenciaControlados;
    }

    public int getPrescripcionesEmitidas() { return prescripcionesEmitidas; }
    public void setPrescripcionesEmitidas(int prescripcionesEmitidas) {
        if (prescripcionesEmitidas < 0)
            throw new IllegalArgumentException("prescripcionesEmitidas no puede ser negativo");
        if (limitePrescripcionesDia > 0 && prescripcionesEmitidas > limitePrescripcionesDia)
            throw new IllegalArgumentException("prescripcionesEmitidas supera el límite diario");
        this.prescripcionesEmitidas = prescripcionesEmitidas;
    }

    public double getTarifaPorPrescripcion() { return tarifaPorPrescripcion; }
    public void setTarifaPorPrescripcion(double tarifaPorPrescripcion) {
        if (tarifaPorPrescripcion < 0)
            throw new IllegalArgumentException("tarifaPorPrescripcion no puede ser negativa");
        this.tarifaPorPrescripcion = tarifaPorPrescripcion;
    }

    @Override
    public String toString() {
        return super.toString()
            + String.format(", limite=%d, licControlados=%s, prescripciones=%d, tarifa=%.2f",
                limitePrescripcionesDia, licenciaControlados, prescripcionesEmitidas, tarifaPorPrescripcion);
    }
}

