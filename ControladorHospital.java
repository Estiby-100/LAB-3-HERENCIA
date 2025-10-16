import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Programación Orientada a Objetos
 * Laboratorio 3 – Herencia (Hospital)
 * Clase: ControladorHospital
 * Descripción: controla el registro de personal, programación/gestión de citas,
 *              reagendamientos con historial y reportes (nómina y agenda).
 * Fecha de creación: 11/10/2025
 * Última modificación: 11/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */
public class ControladorHospital {

    private final List<TrabajadorMedico> personal = new ArrayList<>(); // lista principal de personal
    private final Map<String, TrabajadorMedico> indicePorId = new HashMap<>(); // para búsquedas rápidas por ID

    private final List<Cita> citas = new ArrayList<>();
    private final List<HistorialReagendamiento> historial = new ArrayList<>();

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

 

    // validaciones (ID único). 
    public boolean registrar(TrabajadorMedico t) {
        if (t == null) throw new IllegalArgumentException("trabajador null");
        if (indicePorId.containsKey(t.getIdEmpleado()))
            throw new IllegalArgumentException("ID duplicado: " + t.getIdEmpleado());
        personal.add(t);
        indicePorId.put(t.getIdEmpleado(), t);
        return true;
    }
    // Elimina por ID y devuelve true si se encontró y eliminó.
    public boolean eliminar(String idEmpleado) {
        TrabajadorMedico t = indicePorId.remove(idEmpleado);
        if (t == null) return false;
        return personal.remove(t);
    }

    // Busca por ID y devuelve Optional (vacío si no existe).
    public Optional<TrabajadorMedico> buscarPorId(String idEmpleado) {
        return Optional.ofNullable(indicePorId.get(idEmpleado));
    }

    //Filtra por subclase (por ejemplo, Cirujano.class, Pediatra.class, etc.). 
    public List<TrabajadorMedico> listarPorTipo(Class<?> tipoSubclase) {
        return personal.stream()
                .filter(p -> tipoSubclase.isInstance(p))
                .collect(Collectors.toList());
    }

    
    public List<TrabajadorMedico> todos() {
        return new ArrayList<>(personal);
    }

  

    //Programar cita con selección automática del tipo más adecuado según TipoCita. 
    public Cita programarCita(String paciente, Cita.TipoCita tipo, LocalDateTime fecha) {
        Class<?> preferida = clasePreferidaPara(tipo);
        return programarCita(paciente, tipo, fecha, preferida);
    }

    //programar cita indicando clase preferida
    public Cita programarCita(String paciente, Cita.TipoCita tipo, LocalDateTime fecha, Class<?> preferenciaTipo) {
        if (paciente == null || paciente.isBlank()) throw new IllegalArgumentException("paciente inválido");
        if (tipo == null) throw new IllegalArgumentException("tipo inválido");
        if (fecha == null) throw new IllegalArgumentException("fecha inválida");

        TrabajadorMedico elegido = seleccionarMedico(preferenciaTipo, fecha)
                .or(() -> seleccionarMedico(clasePreferidaPara(tipo), fecha)) // fallback por tipoCita
                .or(() -> seleccionarCualquieraDisponible(fecha))              // último recurso
                .orElseThrow(() -> new IllegalStateException("No hay personal disponible en " + FMT.format(fecha)));

        if (hayConflicto(elegido, fecha))
            throw new IllegalStateException("Conflicto: " + elegido.getIdEmpleado() + " ya tiene cita en " + FMT.format(fecha));

        String id = generarIdCita(tipo);
        Cita c = new Cita(id, paciente, elegido, fecha, tipo);
        citas.add(c);
        return c;
    }

    public boolean confirmarCita(String idCita) { return conCita(idCita, Cita::confirmar); }
    public boolean iniciarCita(String idCita)    { return conCita(idCita, Cita::iniciar); }
    public boolean completarCita(String idCita)  { return conCita(idCita, Cita::completar); }
    public boolean cancelarCita(String idCita)   { return conCita(idCita, Cita::cancelar); }

    //Lista todas las citas.
    public List<Cita> listarPorEstado(Cita.EstadoCita estado) {
        return citas.stream().filter(c -> c.getEstado() == estado).collect(Collectors.toList());
    }

    //Lista citas de un médico por su ID. 
    public List<Cita> listarPorTrabajador(String idEmpleado) {
        return citas.stream()
                .filter(c -> c.getTrabajadorAsignado() != null
                        && c.getTrabajadorAsignado().getIdEmpleado().equals(idEmpleado))
                .collect(Collectors.toList());
    }

    //Verifica si el médico tiene una cita exactamente en la misma fecha/hora.
    private boolean hayConflicto(TrabajadorMedico tm, LocalDateTime fecha) {
        return citas.stream().anyMatch(c ->
                c.getTrabajadorAsignado() != null //si c.getTrabajadorAsignado() no es null y cumple las demás condiciones
                        && c.getTrabajadorAsignado().getIdEmpleado().equals(tm.getIdEmpleado())
                        && c.getFechaHora().equals(fecha)
                        && c.getEstado() != Cita.EstadoCita.CANCELADA);
    }



    // Cambia fecha y registra historial con motivo y usuario.
    public boolean reagendar(String idCita, LocalDateTime nuevaFecha, String motivo, String usuarioAccion) {
        Cita c = buscarCita(idCita).orElseThrow(() -> new NoSuchElementException("Cita no encontrada: " + idCita));
        LocalDateTime anterior = c.getFechaHora();

        // Verifica conflicto para el mismo médico
        if (hayConflicto(c.getTrabajadorAsignado(), nuevaFecha))
            throw new IllegalStateException("Conflicto en nueva fecha para " + c.getTrabajadorAsignado().getIdEmpleado());

        c.reagendar(nuevaFecha, motivo);
        historial.add(new HistorialReagendamiento(
                c.getIdCita(), anterior, nuevaFecha,
                (motivo == null || motivo.isBlank() ? "N/D" : motivo),
                (usuarioAccion == null || usuarioAccion.isBlank() ? "sistema" : usuarioAccion),
                LocalDateTime.now()
        ));
        return true;
    }

    //Lista historial de reagendamientos de una cita por su ID.
    public List<HistorialReagendamiento> historialDeCita(String idCita) {
        return historial.stream().filter(h -> h.getIdCita().equals(idCita)).collect(Collectors.toList());
    }

    

    //llama al método calcularSalario() del TrabajadorMedico dado.
    public double salarioIndividual(TrabajadorMedico t) { return t.calcularSalario(); }

    public double totalGeneral() {
        return personal.stream().mapToDouble(TrabajadorMedico::calcularSalario).sum();
    }

    public Map<String, Double> totalPorDepartamento() {
        return personal.stream().collect(Collectors.groupingBy( // Agrupa por departamento
                TrabajadorMedico::getDepartamento,
                Collectors.summingDouble(TrabajadorMedico::calcularSalario)
        ));
    }
// Agrupa por tipo de trabajador (subclase) y suma salarios
    public Map<String, Double> resumenPorTipo() {
        return personal.stream().collect(Collectors.groupingBy(
                tm -> tm.getClass().getSimpleName(),
                Collectors.summingDouble(TrabajadorMedico::calcularSalario)
        ));
    }

    public String reportePersonal() {
        StringBuilder sb = new StringBuilder(" Personal\n");
        personal.forEach(p -> sb.append(p).append('\n'));
        sb.append("Total Nómina: ").append(String.format("%.2f", totalGeneral())).append('\n');
        return sb.toString();
    }

    public String reporteCitas() {
        StringBuilder sb = new StringBuilder("Citas\n");
        citas.forEach(c -> sb.append(c).append('\n'));
        return sb.toString();
    }

    public String reporteHistorial() {
        StringBuilder sb = new StringBuilder("Historial de Reagendamientos \n");
        historial.forEach(h -> sb.append(h).append('\n'));
        return sb.toString();
    }

    // ==================== SETUP / DEMO (15 MÉDICOS) ====================

    //Crea y registra 15 médicos distribuidos por especialidad.
    public void cargarMedicosIniciales() {
        // 3 Doctores Generales
        registrar(new DoctorGeneral("DG-001","Ana","Medicina",5,5000,"Medicina Interna",20,150,0));
        registrar(new DoctorGeneral("DG-002","Luis","Medicina",3,4800,"Medicina Familiar",18,140,0));
        registrar(new DoctorGeneral("DG-003","María","Medicina",7,5200,"General",22,160,0));

        // 3 Cirujanos
        registrar(new Cirujano("CIR-001","Carlos","Cirugía",8,7000, Arrays.asList("Apendicectomía"),0,450,800));
        registrar(new Cirujano("CIR-002","Roberto","Cirugía",10,7500, Arrays.asList("Colecistectomía"),0,500,900));
        registrar(new Cirujano("CIR-003","Lucía","Cirugía",6,6800, Arrays.asList("Herniorrafia"),0,420,700));

        // 3 Enfermeros
        registrar(new Enfermero("ENF-001","Paola","Enfermería",4,4200, Enfermero.Turno.DIURNO,"Profesional",300));
        registrar(new Enfermero("ENF-002","Diego","Enfermería",5,4300, Enfermero.Turno.NOCTURNO,"Profesional",350));
        registrar(new Enfermero("ENF-003","Marta","Enfermería",2,4000, Enfermero.Turno.DIURNO,"Técnico",250));

        // 3 Radiólogos
        registrar(new Radiologo("RAD-001","Sofía","Imagenología",5,5200, Arrays.asList("RX","TAC"),0,200));
        registrar(new Radiologo("RAD-002","Javier","Imagenología",7,5400, Arrays.asList("RX","RM"),0,220));
        registrar(new Radiologo("RAD-003","Elena","Imagenología",4,5100, Arrays.asList("USG"),0,180));

        // 2 Farmacéuticos
        registrar(new Farmaceutico("FAR-001","Ricardo","Farmacia",6,4600, 40,true,0,60));
        registrar(new Farmaceutico("FAR-002","Patricia","Farmacia",3,4400, 35,false,0,55));

        // 1 Pediatra
        registrar(new Pediatra("PED-001","Valeria","Pediatría",5,5300, 180, 2, 200, 0));
    }

   
//si el tipoPreferido es null, devuelve Optional vacío.
    private Optional<TrabajadorMedico> seleccionarMedico(Class<?> tipoPreferido, LocalDateTime fecha) {
        if (tipoPreferido == null) return Optional.empty();
        return personal.stream()
                .filter(p -> tipoPreferido.isInstance(p))
                .filter(p -> !hayConflicto(p, fecha))
                .findFirst();
    }
//selecciona cualquier médico disponible sin importar su especialidad.
    private Optional<TrabajadorMedico> seleccionarCualquieraDisponible(LocalDateTime fecha) {
        return personal.stream()
                .filter(p -> !hayConflicto(p, fecha))
                .findFirst();
    }

    //Mapea TipoCita a una clase sugerida.
    private Class<?> clasePreferidaPara(Cita.TipoCita tipo) {
        return switch (tipo) {
            case CONSULTA     -> DoctorGeneral.class;
            case CIRUGIA      -> Cirujano.class;
            case PEDIATRIA    -> Pediatra.class;
            case DIAGNOSTICO  -> Radiologo.class;
        };
    }
//busca una cita por su ID y devuelve un Optional (vacío si no existe).
    private Optional<Cita> buscarCita(String idCita) {
        return citas.stream().filter(c -> c.getIdCita().equals(idCita)).findFirst();
    }
//si la cita existe, ejecuta la acción y devuelve true; si no, devuelve false.
    private boolean conCita(String idCita, java.util.function.Consumer<Cita> accion) {
        Optional<Cita> oc = buscarCita(idCita);
        if (oc.isEmpty()) return false;
        accion.accept(oc.get());
        return true;
    }

    private String generarIdCita(Cita.TipoCita tipo) {
        String pref = switch (tipo) {
            case CONSULTA -> "CT";
            case CIRUGIA -> "CG";
            case PEDIATRIA -> "PD";
            case DIAGNOSTICO -> "DG";
        };
        return pref + "-" + (citas.size() + 1); 
    }
}
