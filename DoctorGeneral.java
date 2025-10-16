
/**
 * Programación Orientada a Objetos
 * Laboratorio 3 – Herencia (Hospital)
 * Clase: DoctorGeneral
 * Descripción: especialidad de TrabajadorMedico que modela consultas generales
 *              con salario calculado por consulta atendida.
 * Fecha de creación: 11/10/2025
 * Última modificación: 11/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */
public class DoctorGeneral extends TrabajadorMedico {

    
    private String especializacion;        
    private int capacidadPacientesDia;     
    private double tarifaConsulta;         
    private int consultasAtendidas;        

    
    public DoctorGeneral(String idEmpleado,
                         String nombre,
                         String departamento,
                         int aniosExp,
                         double salarioBase,
                         String especializacion,
                         int capacidadPacientesDia,
                         double tarifaConsulta,
                         int consultasAtendidas) {
        super(idEmpleado, nombre, departamento, aniosExp, salarioBase);
        setEspecializacion(especializacion);
        setCapacidadPacientesDia(capacidadPacientesDia);
        setTarifaConsulta(tarifaConsulta);
        setConsultasAtendidas(consultasAtendidas);
    }

    //Polimorfismo para calcular salario
    @Override
    public double calcularSalario() {
        return salarioBase + (consultasAtendidas * tarifaConsulta);
    }

    
    public void registrarConsulta() {
        if (capacidadPacientesDia > 0 && consultasAtendidas + 1 > capacidadPacientesDia) { //si capacidad es mayor a 0 y consultasAtendidas + 1 supera la capacidad
            throw new IllegalStateException("Se supera la capacidad de pacientes por día");
        }
        consultasAtendidas += 1;
    }

    // Método para agregar múltiples consultas atendidas
    public void agregarConsultas(int n) {
        if (n < 0) throw new IllegalArgumentException("n no puede ser negativo"); 
        if (capacidadPacientesDia > 0 && consultasAtendidas + n > capacidadPacientesDia) {
            throw new IllegalStateException("Se supera la capacidad de pacientes por día");
        }
        consultasAtendidas += n;
    }

    
    public String getEspecializacion() { return especializacion; }
    public void setEspecializacion(String especializacion) {
        if (especializacion == null || especializacion.isBlank())
            throw new IllegalArgumentException("especializacion inválida");
        this.especializacion = especializacion;
    }

    public int getCapacidadPacientesDia() { return capacidadPacientesDia; }
    public void setCapacidadPacientesDia(int capacidadPacientesDia) {
        if (capacidadPacientesDia < 0)
            throw new IllegalArgumentException("capacidadPacientesDia no puede ser negativa");
        this.capacidadPacientesDia = capacidadPacientesDia;
    }

    public double getTarifaConsulta() { return tarifaConsulta; }
    public void setTarifaConsulta(double tarifaConsulta) {
        if (tarifaConsulta < 0)
            throw new IllegalArgumentException("tarifaConsulta no puede ser negativa");
        this.tarifaConsulta = tarifaConsulta;
    }

    public int getConsultasAtendidas() { return consultasAtendidas; }
    public void setConsultasAtendidas(int consultasAtendidas) {
        if (consultasAtendidas < 0)
            throw new IllegalArgumentException("consultasAtendidas no puede ser negativa");
        if (capacidadPacientesDia > 0 && consultasAtendidas > capacidadPacientesDia)
            throw new IllegalArgumentException("consultasAtendidas supera la capacidad diaria");
        this.consultasAtendidas = consultasAtendidas;
    }

    @Override
    public String toString() {
        return super.toString()
                + String.format(", esp='%s', capDia=%d, tarifa=%.2f, atendidas=%d",
                especializacion, capacidadPacientesDia, tarifaConsulta, consultasAtendidas);
    }
}
