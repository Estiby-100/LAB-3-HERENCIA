import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Programación Orientada a Objetos
 * Laboratorio 3 – Herencia (Hospital)
 * Clase: Main
 * Descripción: punto de entrada. Muestra el menú, lee opciones de usuario y
 *              delega la lógica en ControladorHospital. Imprime resultados.
 * Fecha de creación: 11/10/2025
 * Última modificación: 11/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */
public class Main {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        ControladorHospital ctrl = new ControladorHospital();
        Scanner sc = new Scanner(System.in);

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEnteroEnRango(sc, "Elija una opción: ", 0, 12);

            try {
                if (opcion == 1) { // cargar demo (15 médicos)
                    ctrl.cargarMedicosIniciales();
                    System.out.println(">> Cargados 15 médicos de ejemplo.");
                } else if (opcion == 2) { // listar personal
                    System.out.println(ctrl.reportePersonal());
                } else if (opcion == 3) { // programar cita (sin preferencia)
                    String pac = leerTextoNoVacio(sc, "Paciente: ");
                    Cita.TipoCita tipo = leerTipoCita(sc);
                    LocalDateTime fecha = leerFecha(sc, "Fecha (yyyy-MM-dd HH:mm): ");
                    Cita c = ctrl.programarCita(pac, tipo, fecha);
                    System.out.println(">> Cita creada: " + c);
                } else if (opcion == 4) { // programar cita (con preferencia de rol)
                    String pac = leerTextoNoVacio(sc, "Paciente: ");
                    Cita.TipoCita tipo = leerTipoCita(sc);
                    LocalDateTime fecha = leerFecha(sc, "Fecha (yyyy-MM-dd HH:mm): ");
                    Class<?> preferida = leerClasePreferida(sc);
                    Cita c = ctrl.programarCita(pac, tipo, fecha, preferida);
                    System.out.println(">> Cita creada: " + c);
                } else if (opcion == 5) { // confirmar
                    String id = leerTextoNoVacio(sc, "ID de cita a confirmar: ");
                    System.out.println(ctrl.confirmarCita(id) ? ">> Confirmada." : ">> No encontrada.");
                } else if (opcion == 6) { // iniciar
                    String id = leerTextoNoVacio(sc, "ID de cita a iniciar: ");
                    System.out.println(ctrl.iniciarCita(id) ? ">> Iniciada." : ">> No encontrada.");
                } else if (opcion == 7) { // completar
                    String id = leerTextoNoVacio(sc, "ID de cita a completar: ");
                    System.out.println(ctrl.completarCita(id) ? ">> Completada." : ">> No encontrada.");
                } else if (opcion == 8) { // cancelar
                    String id = leerTextoNoVacio(sc, "ID de cita a cancelar: ");
                    System.out.println(ctrl.cancelarCita(id) ? ">> Cancelada." : ">> No encontrada.");
                } else if (opcion == 9) { // reagendar
                    String id = leerTextoNoVacio(sc, "ID de cita a reagendar: ");
                    LocalDateTime nueva = leerFecha(sc, "Nueva fecha (yyyy-MM-dd HH:mm): ");
                    String motivo = leerTextoNoVacio(sc, "Motivo: ");
                    String usuario = leerTextoNoVacio(sc, "Usuario (quién realiza el cambio): ");
                    boolean ok = ctrl.reagendar(id, nueva, motivo, usuario);
                    System.out.println(ok ? ">> Reagendada." : ">> No encontrada.");
                } else if (opcion == 10) { // listar citas
                    System.out.println(ctrl.reporteCitas());
                } else if (opcion == 11) { // historial por cita
                    String id = leerTextoNoVacio(sc, "ID de cita: ");
                    List<HistorialReagendamiento> hs = ctrl.historialDeCita(id);
                    if (hs.isEmpty()) {
                        System.out.println(">> Sin historial para esa cita.");
                    } else {
                        System.out.println("== Historial de " + id + " ==");
                        for (HistorialReagendamiento h : hs) {
                            System.out.println(h);
                        }
                    }
                } else if (opcion == 12) { // reportes de nómina
                    System.out.println(ctrl.reportePersonal());
                    System.out.println("== Totales por Departamento ==");
                    ctrl.totalPorDepartamento().forEach((k, v) ->
                            System.out.println(" - " + k + ": " + String.format("%.2f", v)));
                    System.out.println("== Totales por Tipo (Rol) ==");
                    ctrl.resumenPorTipo().forEach((k, v) ->
                            System.out.println(" - " + k + ": " + String.format("%.2f", v)));
                } else if (opcion == 0) {
                    System.out.println("Saliendo...");
                } else {
                    System.out.println("Opción no válida.");
                }
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException ex) {
                System.out.println("Error: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Error inesperado: " + ex);
            }

            System.out.println(); // línea en blanco
        } while (opcion != 0);

        sc.close();
    }

    // ==================== UI Helpers (sin while(true)) ====================

    private static void mostrarMenu() {
        System.out.println("""
                ================== H O S P I T A L ==================
                1) Cargar médicos de ejemplo (15)
                2) Listar personal y total de nómina
                3) Programar cita (auto por tipo)
                4) Programar cita (con preferencia de rol)
                5) Confirmar cita
                6) Iniciar cita
                7) Completar cita
                8) Cancelar cita
                9) Reagendar cita
                10) Listar citas
                11) Ver historial de una cita
                12) Reporte de nómina (por depto y por tipo)
                0) Salir
                ------------------------------------------------------
                """);
    }

    /** Lee un entero y obliga a estar en [min, max] usando do-while con condición. */
    private static int leerEnteroEnRango(Scanner sc, String prompt, int min, int max) {
        int valor;
        boolean valido;
        do {
            System.out.print(prompt);
            String s = sc.nextLine();
            try {
                valor = Integer.parseInt(s.trim());
                valido = (valor >= min && valor <= max);
                if (!valido) System.out.println("Ingrese un número entre " + min + " y " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
                valor = min - 1; // fuerza repetir
                valido = false;
            }
        } while (!valido);
        return valor;
    }

    /** Lee texto no vacío con do-while condicionado. */
    private static String leerTextoNoVacio(Scanner sc, String prompt) {
        String s;
        do {
            System.out.print(prompt);
            s = sc.nextLine();
            if (s == null || s.isBlank()) {
                System.out.println("No puede estar vacío.");
            }
        } while (s == null || s.isBlank());
        return s.trim();
    }

    /** Lee fecha con do-while mientras el parseo sea inválido. */
    private static LocalDateTime leerFecha(Scanner sc, String prompt) {
        LocalDateTime dt = null;
        boolean ok;
        do {
            System.out.print(prompt);
            String s = sc.nextLine();
            try {
                dt = LocalDateTime.parse(s.trim(), FMT);
                ok = true;
            } catch (Exception e) {
                System.out.println("Formato inválido. Ejemplo: 2025-10-11 14:30");
                ok = false;
            }
        } while (!ok);
        return dt;
    }

    /** Selecciona TipoCita con do-while en rango. */
    private static Cita.TipoCita leerTipoCita(Scanner sc) {
        System.out.println("""
                Tipo de Cita:
                1) CONSULTA
                2) CIRUGIA
                3) PEDIATRIA
                4) DIAGNOSTICO
                """);
        int x = leerEnteroEnRango(sc, "Elija (1-4): ", 1, 4);
        if (x == 1) return Cita.TipoCita.CONSULTA;
        if (x == 2) return Cita.TipoCita.CIRUGIA;
        if (x == 3) return Cita.TipoCita.PEDIATRIA;
        return Cita.TipoCita.DIAGNOSTICO;
    }

    /** Selecciona la clase preferida con do-while en rango. */
    private static Class<?> leerClasePreferida(Scanner sc) {
        System.out.println("""
                Rol preferido:
                1) DoctorGeneral
                2) Cirujano
                3) Enfermero
                4) Radiologo
                5) Farmaceutico
                6) Pediatra
                """);
        int x = leerEnteroEnRango(sc, "Elija (1-6): ", 1, 6);
        if (x == 1) return DoctorGeneral.class;
        if (x == 2) return Cirujano.class;
        if (x == 3) return Enfermero.class;
        if (x == 4) return Radiologo.class;
        if (x == 5) return Farmaceutico.class;
        return Pediatra.class;
    }
}
