import java.time.LocalDateTime;

/**
 * Programación Orientada a Objetos
 * Laboratorio 3 – Herencia (Hospital)
 * Clase: Cita
 * Descripción: entidad de agenda con ciclo de vida (estados) y datos de asignación.
 *              La trazabilidad de motivos de cambio se registra en el controlador
 *              (HistorialReagendamiento).
 * Fecha de creación: 11/10/2025
 * Última modificación: 11/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */
public class Cita {

    public enum TipoCita { CONSULTA, CIRUGIA, PEDIATRIA, DIAGNOSTICO }
    public enum EstadoCita { PROGRAMADA, CONFIRMADA, EN_PROGRESO, COMPLETADA, CANCELADA, REAGENDADA }

    // Atributos
    private final String idCita;
    private String nombrePaciente;
    private TrabajadorMedico trabajadorAsignado;
    private LocalDateTime fechaHora;
    private TipoCita tipo;         // CONSULTA, CIRUGIA, PEDIATRIA, DIAGNOSTICO
    private EstadoCita estado;     // PROGRAMADA → CONFIRMADA → EN_PROGRESO → COMPLETADA | CANCELADA | REAGENDADA

    
    public Cita(String idCita,
                String nombrePaciente,
                TrabajadorMedico trabajadorAsignado,
                LocalDateTime fechaHora,
                TipoCita tipo) {
        if (idCita == null || idCita.isBlank()) throw new IllegalArgumentException("idCita inválido");
        if (nombrePaciente == null || nombrePaciente.isBlank()) throw new IllegalArgumentException("nombrePaciente inválido");
        if (trabajadorAsignado == null) throw new IllegalArgumentException("trabajadorAsignado inválido");
        if (fechaHora == null) throw new IllegalArgumentException("fechaHora inválida");
        if (tipo == null) throw new IllegalArgumentException("tipo inválido");

        this.idCita = idCita;
        this.nombrePaciente = nombrePaciente;
        this.trabajadorAsignado = trabajadorAsignado;
        this.fechaHora = fechaHora;
        this.tipo = tipo;
        this.estado = EstadoCita.PROGRAMADA;
    }

    /// si no está en el estado correcto lanza excepción
    public void confirmar() {
        if (estado != EstadoCita.PROGRAMADA) throw new IllegalStateException("Solo se puede confirmar una cita PROGRAMADA");
        estado = EstadoCita.CONFIRMADA;
    }

    public void iniciar() {
        if (estado != EstadoCita.CONFIRMADA) throw new IllegalStateException("Solo se puede iniciar una cita CONFIRMADA");
        estado = EstadoCita.EN_PROGRESO;
    }

    public void completar() {
        if (estado != EstadoCita.EN_PROGRESO) throw new IllegalStateException("Solo se puede completar una cita EN_PROGRESO");
        estado = EstadoCita.COMPLETADA;
    }

    public void cancelar() {
        if (estado == EstadoCita.COMPLETADA) throw new IllegalStateException("No se puede cancelar una cita COMPLETADA");
        estado = EstadoCita.CANCELADA;
    }

    // Reagenda la cita cambiando fecha/hora y estado a REAGENDADA.
    // El motivo se registra en HistorialReagendamiento desde el controlador.
    public void reagendar(LocalDateTime nuevaFecha, String motivo) {
        if (nuevaFecha == null) throw new IllegalArgumentException("nuevaFecha inválida");
        if (estado == EstadoCita.COMPLETADA) throw new IllegalStateException("No se puede reagendar una cita COMPLETADA");
        this.fechaHora = nuevaFecha;
        this.estado = EstadoCita.REAGENDADA;
    }

    
    public String getIdCita() { return idCita; }

    public String getNombrePaciente() { return nombrePaciente; }
    public void setNombrePaciente(String nombrePaciente) {
        if (nombrePaciente == null || nombrePaciente.isBlank())
            throw new IllegalArgumentException("nombrePaciente inválido");
        this.nombrePaciente = nombrePaciente;
    }

    public TrabajadorMedico getTrabajadorAsignado() { return trabajadorAsignado; }
    public void setTrabajadorAsignado(TrabajadorMedico trabajadorAsignado) {
        if (trabajadorAsignado == null) throw new IllegalArgumentException("trabajadorAsignado inválido");
        this.trabajadorAsignado = trabajadorAsignado;
    }

    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) {
        if (fechaHora == null) throw new IllegalArgumentException("fechaHora inválida");
        this.fechaHora = fechaHora;
    }

    public TipoCita getTipo() { return tipo; }
    public void setTipo(TipoCita tipo) {
        if (tipo == null) throw new IllegalArgumentException("tipo inválido");
        this.tipo = tipo;
    }

    public EstadoCita getEstado() { return estado; }

    @Override
    public String toString() {
        return "Cita{id='%s', paciente='%s', fecha=%s, tipo=%s, estado=%s, medico=%s}"
                .formatted(idCita, nombrePaciente, fechaHora, tipo, estado,
                        (trabajadorAsignado != null ? trabajadorAsignado.getIdEmpleado() : "N/D")); //“si hay médico asignado, muestra su ID; si no, muestra ‘N/D’”.
    }
}
