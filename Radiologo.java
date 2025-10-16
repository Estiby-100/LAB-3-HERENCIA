

import java.util.ArrayList;
import java.util.List;

/**
 * Programación Orientada a Objetos
 * Laboratorio 3 – Herencia (Hospital)
 * Clase: Radiologo
 * Descripción: especialidad de TrabajadorMedico que realiza estudios de imagen
 *              con salario calculado por estudio realizado y control de equipos certificados.
 * Fecha de creación: 11/10/2025
 * Última modificación: 11/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */
public class Radiologo extends TrabajadorMedico {

    private List<String> equiposCertificados; 
    private int estudiosRealizados;           
    private double tarifaPorEstudio;          

    
    public Radiologo(String idEmpleado,
                     String nombre,
                     String departamento,
                     int aniosExp,
                     double salarioBase,
                     List<String> equiposCertificados,
                     int estudiosRealizados,
                     double tarifaPorEstudio) {
        super(idEmpleado, nombre, departamento, aniosExp, salarioBase);
        setEquiposCertificados(equiposCertificados);
        setEstudiosRealizados(estudiosRealizados);
        setTarifaPorEstudio(tarifaPorEstudio);
    }

    
    @Override
    public double calcularSalario() {
        return salarioBase + (estudiosRealizados * tarifaPorEstudio);
    }

    
    //Registra un estudio realizado, validando que el equipo esté certificado.
    public void registrarEstudio(String equipo) {
        if (equipo == null || equipo.isBlank())
            throw new IllegalArgumentException("equipo inválido");
        if (!equiposCertificados.contains(equipo))
            throw new IllegalStateException("equipo no certificado para este radiólogo: " + equipo);
        estudiosRealizados += 1;
    }

    // Agrega varios estudios (si todos usan equipos certificados)
    public void agregarEstudios(String equipo, int cantidad) {
        if (cantidad < 0) throw new IllegalArgumentException("cantidad no puede ser negativa");
        if (!equiposCertificados.contains(equipo))
            throw new IllegalStateException("equipo no certificado para este radiólogo: " + equipo);
        estudiosRealizados += cantidad;
    }

    // Autoriza un nuevo equipo para este radiólogo. 
    public void certificarEquipo(String equipo) {
        if (equipo == null || equipo.isBlank())
            throw new IllegalArgumentException("equipo inválido");
        if (!equiposCertificados.contains(equipo)) {
            equiposCertificados.add(equipo);
        }
    }

    
    public List<String> getEquiposCertificados() {
        return new ArrayList<>(equiposCertificados); // copia defensiva
    }
    public void setEquiposCertificados(List<String> equiposCertificados) {
        if (equiposCertificados == null)
            throw new IllegalArgumentException("equiposCertificados no puede ser null");
        this.equiposCertificados = new ArrayList<>(equiposCertificados);
    }

    public int getEstudiosRealizados() { return estudiosRealizados; }
    public void setEstudiosRealizados(int estudiosRealizados) {
        if (estudiosRealizados < 0)
            throw new IllegalArgumentException("estudiosRealizados no puede ser negativo");
        this.estudiosRealizados = estudiosRealizados;
    }

    public double getTarifaPorEstudio() { return tarifaPorEstudio; }
    public void setTarifaPorEstudio(double tarifaPorEstudio) {
        if (tarifaPorEstudio < 0)
            throw new IllegalArgumentException("tarifaPorEstudio no puede ser negativa");
        this.tarifaPorEstudio = tarifaPorEstudio;
    }

    @Override
    public String toString() {
        return super.toString()
            + String.format(", equipos=%s, estudios=%d, tarifaEstudio=%.2f",
                equiposCertificados, estudiosRealizados, tarifaPorEstudio);
    }
}
