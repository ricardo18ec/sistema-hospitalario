import java.text.DecimalFormat;

/**
 * Farmaceutico
 * Subclase que controla prescripciones y licencias para sustancias controladas.
 */
public class Farmaceutico extends TrabajadorMedico {
    private int prescripcionesDia;
    private boolean licenciaControladas;
    private double comisionPorPrescripcion; // si aplica

    public Farmaceutico(int id, String nombre, String departamento, int experiencia,
                        double salarioBase, int prescripcionesDia, boolean licenciaControladas,
                        double comisionPorPrescripcion) {
        super(id, nombre, departamento, experiencia, salarioBase);
        this.prescripcionesDia = prescripcionesDia;
        this.licenciaControladas = licenciaControladas;
        this.comisionPorPrescripcion = comisionPorPrescripcion;
    }

    public int getPrescripcionesDia() { return prescripcionesDia; }
    public boolean isLicenciaControladas() { return licenciaControladas; }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (prescripcionesDia * comisionPorPrescripcion);
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#0.00");
        return super.toString() + " | Farmaceutico | Prescripciones/día: " + prescripcionesDia
                + " | Licencia controladas: " + licenciaControladas
                + " | SalarioTotal: Q" + df.format(calcularSalario());
    }
}


