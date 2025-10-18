import java.text.DecimalFormat;

/**
 * Clase abstracta TrabajadorMedico
 * Define atributos y comportamiento común para todo el personal médico.
 *
 * Autor: Ricardo Escobar
 * Curso: Laboratorio 3 - Herencia
 */
public abstract class TrabajadorMedico {
    private int idEmpleado;
    private String nombre;
    private String departamento;
    private int aniosExperiencia;
    private double salarioBase;

    /**
     * Constructor de TrabajadorMedico
     */
    public TrabajadorMedico(int idEmpleado, String nombre, String departamento,
                            int aniosExperiencia, double salarioBase) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.departamento = departamento;
        this.aniosExperiencia = aniosExperiencia;
        this.salarioBase = salarioBase;
    }

    // Getters y setters
    public int getIdEmpleado() { return idEmpleado; }
    public String getNombre() { return nombre; }
    public String getDepartamento() { return departamento; }
    public int getAniosExperiencia() { return aniosExperiencia; }
    public double getSalarioBase() { return salarioBase; }

    public void setDepartamento(String departamento) { this.departamento = departamento; }
    public void setAniosExperiencia(int anios) { this.aniosExperiencia = anios; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }

    /**
     * Método abstracto: cada subtipo implementa su forma de calcular salario.
     * @return salario calculado (double)
     */
    public abstract double calcularSalario();

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#0.00");
        return "[" + idEmpleado + "] " + nombre + " - " + departamento
                + " | Experiencia: " + aniosExperiencia + " años | SalarioBase: Q" + df.format(salarioBase);
    }
}

