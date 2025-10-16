import java.time.LocalDateTime;

/**
 * Programación Orientada a Objetos
 * Laboratorio 3 – Herencia (Hospital)
 * Clase: HistorialReagendamiento
 * Descripción: registro de cambios de fecha/hora de una cita, con motivo y responsable.
 * Fecha de creación: 11/10/2025
 * Última modificación: 11/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */
public class HistorialReagendamiento {

    
    private final String idCita;               // referencia a la cita afectada
    private final LocalDateTime fechaAnterior; // fecha/hora original
    private final LocalDateTime nuevaFecha;    // fecha/hora nueva
    private final String motivo;               // razón del cambio
    private final String usuarioAccion;        // quién realizó el cambio (recepción, sistema, etc.)
    private final LocalDateTime fechaRegistro; // cuándo se registró este historial

    
    public HistorialReagendamiento(String idCita,
                                   LocalDateTime fechaAnterior,
                                   LocalDateTime nuevaFecha,
                                   String motivo,
                                   String usuarioAccion,
                                   LocalDateTime fechaRegistro) {
        if (idCita == null || idCita.isBlank()) throw new IllegalArgumentException("idCita inválido");
        if (fechaAnterior == null) throw new IllegalArgumentException("fechaAnterior inválida");
        if (nuevaFecha == null) throw new IllegalArgumentException("nuevaFecha inválida");
        if (motivo == null || motivo.isBlank()) throw new IllegalArgumentException("motivo inválido");
        if (usuarioAccion == null || usuarioAccion.isBlank()) throw new IllegalArgumentException("usuarioAccion inválido");
        if (fechaRegistro == null) throw new IllegalArgumentException("fechaRegistro inválida");

        this.idCita = idCita;
        this.fechaAnterior = fechaAnterior;
        this.nuevaFecha = nuevaFecha;
        this.motivo = motivo;
        this.usuarioAccion = usuarioAccion;
        this.fechaRegistro = fechaRegistro;
    }

    
    public String getIdCita() { return idCita; }
    public LocalDateTime getFechaAnterior() { return fechaAnterior; }
    public LocalDateTime getNuevaFecha() { return nuevaFecha; }
    public String getMotivo() { return motivo; }
    public String getUsuarioAccion() { return usuarioAccion; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }

    @Override
    public String toString() {
        return "HistorialReagendamiento{cita='%s', de=%s, a=%s, motivo='%s', por='%s', registro=%s}"
                .formatted(idCita, fechaAnterior, nuevaFecha, motivo, usuarioAccion, fechaRegistro);
    }
}

