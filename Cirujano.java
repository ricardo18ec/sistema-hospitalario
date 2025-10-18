import java.text.DecimalFormat;
import java.util.ArrayList;

/**
 * Cirujano
 * Subclase especializada que realiza cirugías; salario incluye horas y bono de riesgo.
 */
public class Cirujano extends TrabajadorMedico {
    private ArrayList<String> tiposOperacion;
    private int horasCirugia;
    private double bonoRiesgo;
    private double tarifaHora; // tarifa por hora quirúrgica

    public Cirujano(int id, String nombre, String departamento, int experiencia,
                    double salarioBase, double tarifaHora, double bonoRiesgo) {
        super(id, nombre, departamento, experiencia, salarioBase);
        this.tiposOperacion = new ArrayList<>();
        this.horasCirugia = 0;
        this.bonoRiesgo = bonoRiesgo;
        this.tarifaHora = tarifaHora;
    }

    public void agregarTipoOperacion(String op) { tiposOperacion.add(op); }
    public ArrayList<String> getTiposOperacion() { return tiposOperacion; }

    public int getHorasCirugia() { return horasCirugia; }
    public void setHorasCirugia(int h) { this.horasCirugia = h; }
    public void incrementarHoras(int h) { this.horasCirugia += h; }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (horasCirugia * tarifaHora) + bonoRiesgo;
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#0.00");
        return super.toString() + " | Cirujano | Horas: " + horasCirugia
                + " | Bono: Q" + df.format(bonoRiesgo)
                + " | SalarioTotal: Q" + df.format(calcularSalario());
    }
}


