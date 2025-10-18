import java.text.DecimalFormat;
import java.util.ArrayList;

/**
 * Radiologo
 * Subclase que realiza estudios por imagen; salario incluye tarifa por estudio.
 */
public class Radiologo extends TrabajadorMedico {
    private ArrayList<String> equiposCertificados;
    private double tarifaEstudio;
    private int estudiosRealizados;

    public Radiologo(int id, String nombre, String departamento, int experiencia,
                     double salarioBase, double tarifaEstudio) {
        super(id, nombre, departamento, experiencia, salarioBase);
        this.equiposCertificados = new ArrayList<>();
        this.tarifaEstudio = tarifaEstudio;
        this.estudiosRealizados = 0;
    }

    public void agregarEquipo(String equipo) { equiposCertificados.add(equipo); }
    public ArrayList<String> getEquiposCertificados() { return equiposCertificados; }

    public int getEstudiosRealizados() { return estudiosRealizados; }
    public void incrementarEstudios(int n) { this.estudiosRealizados += n; }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + (estudiosRealizados * tarifaEstudio);
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#0.00");
        return super.toString() + " | Radiologo | Estudios: " + estudiosRealizados
                + " | Tarifa: Q" + df.format(tarifaEstudio)
                + " | SalarioTotal: Q" + df.format(calcularSalario());
    }
}


