import java.text.DecimalFormat;

/**
 * Enfermero
 * Subclase que representa enfermeros con turno y posible bonificación nocturna.
 */
public class Enfermero extends TrabajadorMedico {
    private String turno; // "diurno" o "nocturno"
    private String nivelCertificacion;
    private double bonificacionNocturna; // importe fijo o porcentaje que se suma

    public Enfermero(int id, String nombre, String departamento, int experiencia,
                     double salarioBase, String turno, String nivelCertificacion, double bonificacionNocturna) {
        super(id, nombre, departamento, experiencia, salarioBase);
        this.turno = turno;
        this.nivelCertificacion = nivelCertificacion;
        this.bonificacionNocturna = bonificacionNocturna;
    }

    public String getTurno() { return turno; }
    public String getNivelCertificacion() { return nivelCertificacion; }

    @Override
    public double calcularSalario() {
        if ("nocturno".equalsIgnoreCase(turno)) {
            return getSalarioBase() + bonificacionNocturna;
        } else {
            return getSalarioBase();
        }
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#0.00");
        return super.toString() + " | Enfermero (" + turno + ") | Nivel: " + nivelCertificacion
                + " | SalarioTotal: Q" + df.format(calcularSalario());
    }
}


