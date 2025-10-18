import java.text.DecimalFormat;

/**
 * Terapeuta
 * Subclase para terapeutas con sesiones y duración promedio.
 */
public class Terapeuta extends TrabajadorMedico {
    private String tipoTerapia;
    private int duracionSesion; // minutos
    private int sesionesRealizadas;
    private double tarifaPorSesion;

    public Terapeuta(int id, String nombre, String departamento, int experiencia,
                     double salarioBase, String tipoTerapia, int duracionSesion, double tarifaPorSesion) {
        super(id, nombre, departamento, experiencia, salarioBase);
        this.tipoTerapia = tipoTerapia;
        this.duracionSesion = duracionSesion;
        this.sesionesRealizadas = 0;
        this.tarifaPorSesion = tarifaPorSesion;
    }

    public void registrarSesion() { sesionesRealizadas++; }
    public int getSesionesRealizadas() { return sesionesRealizadas; }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (sesionesRealizadas * tarifaPorSesion);
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#0.00");
        return super.toString() + " | Terapeuta (" + tipoTerapia + ") | Sesiones: " + sesionesRealizadas
                + " | SalarioTotal: Q" + df.format(calcularSalario());
    }
}


