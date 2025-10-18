import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * CitaMedica
 * Representa una cita con paciente, medico, fecha/hora, tipo y estado.
 */
public class CitaMedica {
    private int idCita;
    private String paciente;
    private TrabajadorMedico medico;
    private LocalDateTime fecha;
    private String tipo; // consulta, cirugia, terapia, diagnostico
    private String estado; // PROGRAMADA, CONFIRMADA, EN_PROGRESO, COMPLETADA, CANCELADA, REAGENDADA

    private static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public CitaMedica(int idCita, String paciente, TrabajadorMedico medico, LocalDateTime fecha, String tipo) {
        this.idCita = idCita;
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.tipo = tipo;
        this.estado = "PROGRAMADA";
    }

    public int getIdCita() { return idCita; }
    public String getPaciente() { return paciente; }
    public TrabajadorMedico getMedico() { return medico; }
    public LocalDateTime getFecha() { return fecha; }
    public String getTipo() { return tipo; }
    public String getEstado() { return estado; }

    public void cambiarEstado(String nuevoEstado) { this.estado = nuevoEstado; }

    public void reagendar(LocalDateTime nuevaFecha) {
        this.fecha = nuevaFecha;
        this.estado = "REAGENDADA";
    }

    @Override
    public String toString() {
        return "Cita[" + idCita + "] Paciente: " + paciente + " | Medico: " + medico.getNombre()
                + " | Fecha: " + fecha.format(fmt) + " | Tipo: " + tipo + " | Estado: " + estado;
    }
}


