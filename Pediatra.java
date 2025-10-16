

/**
 * Programación Orientada a Objetos
 * Laboratorio 3 – Herencia (Hospital)
 * Clase: Pediatra
 * Descripción: especialidad de TrabajadorMedico enfocada en consultas pediátricas
 *              y guardias nocturnas; salario por consulta + bono por guardia.
 * Fecha de creación: 11/10/2025
 * Última modificación: 11/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */
public class Pediatra extends TrabajadorMedico {

    
    private double tarifaConsultaPediatrica; 
    private int guardiasNocturnas;          
    private double bonoGuardia;            
    private int consultasPediatria;         // acumulado de consultas

    
    public Pediatra(String idEmpleado,
                    String nombre,
                    String departamento,
                    int aniosExp,
                    double salarioBase,
                    double tarifaConsultaPediatrica,
                    int guardiasNocturnas,
                    double bonoGuardia,
                    int consultasPediatria) {
        super(idEmpleado, nombre, departamento, aniosExp, salarioBase);
        setTarifaConsultaPediatrica(tarifaConsultaPediatrica);
        setGuardiasNocturnas(guardiasNocturnas);
        setBonoGuardia(bonoGuardia);
        setConsultasPediatria(consultasPediatria);
    }

    
    @Override
    public double calcularSalario() {
        return salarioBase
                + (consultasPediatria * tarifaConsultaPediatrica)
                + (guardiasNocturnas * bonoGuardia);
    }

   //Registra una consulta pediátrica.
    public void registrarConsulta() {
        consultasPediatria += 1;
    }

    //se agregan n consultas (n >= 0).
    public void agregarConsultas(int n) {
        if (n < 0) throw new IllegalArgumentException("n no puede ser negativo");
        consultasPediatria += n;
    }

    //Agrega n guardias (n >= 0)
    public void agregarGuardias(int n) {
        if (n < 0) throw new IllegalArgumentException("n no puede ser negativo");
        guardiasNocturnas += n;
    }

    
    public double getTarifaConsultaPediatrica() { return tarifaConsultaPediatrica; }
    public void setTarifaConsultaPediatrica(double tarifaConsultaPediatrica) {
        if (tarifaConsultaPediatrica < 0)
            throw new IllegalArgumentException("tarifaConsultaPediatrica no puede ser negativa");
        this.tarifaConsultaPediatrica = tarifaConsultaPediatrica;
    }

    public int getGuardiasNocturnas() { return guardiasNocturnas; }
    public void setGuardiasNocturnas(int guardiasNocturnas) {
        if (guardiasNocturnas < 0)
            throw new IllegalArgumentException("guardiasNocturnas no puede ser negativa");
        this.guardiasNocturnas = guardiasNocturnas;
    }

    public double getBonoGuardia() { return bonoGuardia; }
    public void setBonoGuardia(double bonoGuardia) {
        if (bonoGuardia < 0)
            throw new IllegalArgumentException("bonoGuardia no puede ser negativo");
        this.bonoGuardia = bonoGuardia;
    }

    public int getConsultasPediatria() { return consultasPediatria; }
    public void setConsultasPediatria(int consultasPediatria) {
        if (consultasPediatria < 0)
            throw new IllegalArgumentException("consultasPediatria no puede ser negativa");
        this.consultasPediatria = consultasPediatria;
    }

    @Override
    public String toString() {
        return super.toString()
            + String.format(", tarifaPedia=%.2f, guardias=%d, bonoGuardia=%.2f, consultas=%d",
                tarifaConsultaPediatrica, guardiasNocturnas, bonoGuardia, consultasPediatria);
    }
}
