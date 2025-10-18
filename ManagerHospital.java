import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * ManagerHospital
 * Controla registro de personal, citas, reagendamientos y generación de nómina.
 * No imprime por consola; devuelve datos para que Main muestre.
 */
public class ManagerHospital {
    private List<TrabajadorMedico> personal;
    private List<CitaMedica> citas;
    private HistorialCitas historial;

    public ManagerHospital() {
        personal = new ArrayList<>();
        citas = new ArrayList<>();
        historial = new HistorialCitas();
    }

    public void registrarTrabajador(TrabajadorMedico t) { personal.add(t); }
    public List<TrabajadorMedico> getPersonal() { return new ArrayList<>(personal); }

    public void registrarCita(CitaMedica c) { citas.add(c); }
    public List<CitaMedica> getCitas() { return new ArrayList<>(citas); }

    public HistorialCitas getHistorial() { return historial; }

    public TrabajadorMedico buscarMedicoPorNombre(String nombre) {
        for (TrabajadorMedico t : personal) {
            if (t.getNombre().equalsIgnoreCase(nombre)) return t;
        }
        return null;
    }

    public List<String> listarCitasPorEstado(String estado) {
        List<String> out = new ArrayList<>();
        for (CitaMedica c : citas) {
            if (c.getEstado().equalsIgnoreCase(estado)) {
                out.add(c.toString());
            }
        }
        return out;
    }

    /**
     * Reagenda una cita por id; actualiza historial y estado.
     */
    public boolean reagendarCita(int idCita, LocalDateTime nuevaFecha) {
        for (CitaMedica c : citas) {
            if (c.getIdCita() == idCita) {
                LocalDateTime anterior = c.getFecha();
                c.reagendar(nuevaFecha);
                String evento = "Cita " + idCita + " reagendada de " + anterior + " a " + nuevaFecha;
                historial.agregarRegistro(evento);
                return true;
            }
        }
        return false;
    }

    /**
     * Genera la nómina: usa polimorfismo en calcularSalario().
     * Retorna una lista de strings con resumen salarial.
     */
    public List<String> generarNomina() {
        List<String> nomina = new ArrayList<>();
        for (TrabajadorMedico t : personal) {
            double salario = t.calcularSalario();
            nomina.add(t.getNombre() + " (ID " + t.getIdEmpleado() + ") - Q" + String.format("%.2f", salario));
        }
        return nomina;
    }

    /**
     * Asignación simple: busca primero medico disponible por departamento/especialidad.
     * (Comportamiento básico; puedes extender la lógica).
     */
    public TrabajadorMedico asignarMedicoPorDepartamento(String departamento) {
        for (TrabajadorMedico t : personal) {
            if (t.getDepartamento().equalsIgnoreCase(departamento)) return t;
        }
        return null;
    }

    /**
     * Obtener reporte general (resúmenes) sin imprimir.
     */
    public List<String> obtenerReporteGeneral() {
        List<String> report = new ArrayList<>();
        report.add("Total personal: " + personal.size());
        report.add("Total citas: " + citas.size());
        double totalNomina = 0;
        for (TrabajadorMedico t : personal) totalNomina += t.calcularSalario();
        report.add("Nómina total estimada: Q" + String.format("%.2f", totalNomina));
        return report;
    }
}
