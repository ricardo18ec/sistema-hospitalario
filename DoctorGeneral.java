import java.text.DecimalFormat;

/**
 * DoctorGeneral
 * Doctor que atiende consultas; salario depende de consultas realizadas.
 */
public class DoctorGeneral extends TrabajadorMedico {
    private String especialidad;
    private int pacientesPorDia;
    private double tarifaConsulta;
    private int consultasRealizadas; // registro dinámico (puede actualizarse)

    public DoctorGeneral(int id, String nombre, String departamento, int experiencia,
                         double salarioBase, String especialidad,
                         int pacientesPorDia, double tarifaConsulta) {
        super(id, nombre, departamento, experiencia, salarioBase);
        this.especialidad = especialidad;
        this.pacientesPorDia = pacientesPorDia;
        this.tarifaConsulta = tarifaConsulta;
        this.consultasRealizadas = 0;
    }

    public String getEspecialidad() { return especialidad; }
    public int getPacientesPorDia() { return pacientesPorDia; }
    public double getTarifaConsulta() { return tarifaConsulta; }
    public int getConsultasRealizadas() { return consultasRealizadas; }

    public void setConsultasRealizadas(int n) { this.consultasRealizadas = n; }
    public void incrementarConsultas(int n) { this.consultasRealizadas += n; }

    @Override
    public double calcularSalario() {
        // salario base más ingresos por consultas realizadas
        return getSalarioBase() + (consultasRealizadas * tarifaConsulta);
    }

    @Override
    public String toString() {
        DecimalFormat df = new DecimalFormat("#0.00");
        return super.toString() + " | DoctorGeneral (" + especialidad + ") | Consultas: "
                + consultasRealizadas + " | Tarifa: Q" + df.format(tarifaConsulta)
                + " | SalarioTotal: Q" + df.format(calcularSalario());
    }
}

