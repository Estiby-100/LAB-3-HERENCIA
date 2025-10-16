

/**
 * Programación Orientada a Objetos
 * Laboratorio 3 – Herencia (Hospital)
 * Clase: Enfermero
 * Descripción: especialidad de TrabajadorMedico para soporte clínico continuo;
 *              contempla bonificación por turno (p. ej., nocturno).
 * Fecha de creación: 11/10/2025
 * Última modificación: 11/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */
public class Enfermero extends TrabajadorMedico {

    
    public enum Turno { DIURNO, NOCTURNO }

    // Atributos propios
    private Turno turno;                 // DIURNO / NOCTURNO
    private String nivelCertificacion;   
    private double bonoNocturno;         

    public Enfermero(String idEmpleado,
                     String nombre,
                     String departamento,
                     int aniosExp,
                     double salarioBase,
                     Turno turno,
                     String nivelCertificacion,
                     double bonoNocturno) {
        super(idEmpleado, nombre, departamento, aniosExp, salarioBase);
        setTurno(turno);
        setNivelCertificacion(nivelCertificacion);
        setBonoNocturno(bonoNocturno);
    }

    
    @Override
    public double calcularSalario() {
        double total = salarioBase;
        if (turno == Turno.NOCTURNO) { // si es turno nocturno, se añade el bono
            total += bonoNocturno;
        }
        return total;
    }

    
    public Turno getTurno() { return turno; }
    public void setTurno(Turno turno) {
        if (turno == null) throw new IllegalArgumentException("turno inválido");
        this.turno = turno;
    }

    public String getNivelCertificacion() { return nivelCertificacion; }
    public void setNivelCertificacion(String nivelCertificacion) {
        if (nivelCertificacion == null || nivelCertificacion.isBlank())
            throw new IllegalArgumentException("nivelCertificacion inválido");
        this.nivelCertificacion = nivelCertificacion;
    }

    public double getBonoNocturno() { return bonoNocturno; }
    public void setBonoNocturno(double bonoNocturno) {
        if (bonoNocturno < 0) throw new IllegalArgumentException("bonoNocturno no puede ser negativo");
        this.bonoNocturno = bonoNocturno;
    }

    @Override
    public String toString() {
        return super.toString()
            + String.format(", turno=%s, nivel='%s', bonoNocturno=%.2f",
                turno, nivelCertificacion, bonoNocturno);
    }
}
