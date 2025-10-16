

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Programación Orientada a Objetos
 * Laboratorio 3 – Herencia (Hospital)
 * Clase: TrabajadorMedico
 * Descripción: superclase abstracta del personal médico; unifica atributos comunes
 *              y define el cálculo salarial
 *              y verificación básica de disponibilidad.
 * Fecha de creación: 11/10/2025
 * Última modificación: 11/10/2025
 * Fuente de información y ayuda: ChatGPT (OpenAI)
 */
public abstract class TrabajadorMedico {

    
    private final String idEmpleado;     
    private String nombre;
    private String departamento;
    private int aniosExp;
    protected double salarioBase;        // protegida para que subclases puedan usarla

    public TrabajadorMedico(String idEmpleado, String nombre, String departamento, int aniosExp, double salarioBase) { //se valida si algun texto es nuloo algun numero es negativo y lanza IllegalArgumentException para impedir crear un objeto inválido.
        if (idEmpleado == null || idEmpleado.isBlank()) throw new IllegalArgumentException("idEmpleado inválido"); 
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("nombre inválido");
        if (departamento == null || departamento.isBlank()) throw new IllegalArgumentException("departamento inválido");
        if (aniosExp < 0) throw new IllegalArgumentException("aniosExp no puede ser negativo");
        if (salarioBase < 0) throw new IllegalArgumentException("salarioBase no puede ser negativo");

        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.departamento = departamento;
        this.aniosExp = aniosExp;
        this.salarioBase = salarioBase;
    }


    public abstract double calcularSalario();

    public boolean disponibleEn(LocalDateTime fechaHora) { 
        return true;
    }


    public String getIdEmpleado() { return idEmpleado; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("nombre inválido"); //se valida que el nombre no sea nulo o vacío
        this.nombre = nombre;
    }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) {
        if (departamento == null || departamento.isBlank()) throw new IllegalArgumentException("departamento inválido");
        this.departamento = departamento;
    }

    public int getAniosExp() { return aniosExp; }
    public void setAniosExp(int aniosExp) {
        if (aniosExp < 0) throw new IllegalArgumentException("aniosExp no puede ser negativo");
        this.aniosExp = aniosExp;
    }

    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) {
        if (salarioBase < 0) throw new IllegalArgumentException("salarioBase no puede ser negativo");
        this.salarioBase = salarioBase;
    }

    
    @Override
    public String toString() {
        return "%s{id='%s', nombre='%s', depto='%s', exp=%d, base=%.2f}" //esto es para formatear la salida del objeto
                .formatted(getClass().getSimpleName(), idEmpleado, nombre, departamento, aniosExp, salarioBase);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; 
        if (!(o instanceof TrabajadorMedico that)) return false; //si objeto no es instancia de TrabajadorMedico, retorna false
        return Objects.equals(idEmpleado, that.idEmpleado); //se comparan los idEmpleado para determinar igualdad
    }

    @Override
    public int hashCode() { //el hashcode sirve para estructuras de datos en este caso se usa idEmpleado
        return Objects.hash(idEmpleado);
    }
}

