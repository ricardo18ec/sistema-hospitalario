import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

/**
 * Main: Vista de consola
 * Única clase que imprime y lee del usuario.
 */
public class Main {
    public static void main(String[] args) {
        ManagerHospital manager = new ManagerHospital();
        Scanner sc = new Scanner(System.in);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        // datos de ejemplo (puedes eliminar o comentar)
        manager.registrarTrabajador(new DoctorGeneral(1, "Dr. Pérez", "Medicina General", 10, 7000, "Medicina General", 20, 100));
        manager.registrarTrabajador(new Cirujano(2, "Dra. López", "Cirugía", 12, 9000, 200, 1500));
        manager.registrarTrabajador(new Enfermero(3, "Ana", "Urgencias", 5, 3000, "nocturno", "Nivel 2", 200));
        manager.registrarTrabajador(new Radiologo(4, "Ing. Ruiz", "Radiología", 8, 6000, 250));
        manager.registrarTrabajador(new Farmaceutico(5, "Carlos", "Farmacia", 6, 3500, 30, true, 5));
        manager.registrarTrabajador(new Terapeuta(6, "Laura", "Terapia", 4, 3200, "Fisioterapia", 45, 200));

        int opcion = -1;
        int nextCitaId = 1;

        do {
            System.out.println("\\n=== SISTEMA HOSPITALARIO ===");
            System.out.println("1) Registrar trabajador (ejemplo rápido)");
            System.out.println("2) Registrar cita");
            System.out.println("3) Listar citas por estado");
            System.out.println("4) Reagendar cita");
            System.out.println("5) Generar nómina");
            System.out.println("6) Ver historial de cambios");
            System.out.println("7) Ver reporte general");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Registro rápido: se añadieron trabajadores de ejemplo.");
                    break;
                case 2:
                    System.out.print("Nombre del paciente: ");
                    String paciente = sc.nextLine();
                    System.out.print("Departamento requerido (ej: Medicina General, Cirugía, Terapia, Radiología): ");
                    String dept = sc.nextLine();
                    System.out.print("Tipo de cita (consulta/cirugia/terapia/diagnostico): ");
                    String tipo = sc.nextLine();
                    System.out.print("Fecha y hora (yyyy-MM-dd HH:mm): ");
                    String fechaStr = sc.nextLine();
                    LocalDateTime fecha = LocalDateTime.parse(fechaStr, fmt);
                    TrabajadorMedico asignado = manager.asignarMedicoPorDepartamento(dept);
                    if (asignado == null) {
                        System.out.println("No se encontró médico en ese departamento.");
                    } else {
                        CitaMedica c = new CitaMedica(nextCitaId++, paciente, asignado, fecha, tipo);
                        manager.registrarCita(c);
                        manager.getHistorial().agregarRegistro("Cita " + c.getIdCita() + " programada para " + fecha);
                        System.out.println("Cita creada: " + c.toString());
                    }
                    break;
                case 3:
                    System.out.print("Estado a listar (PROGRAMADA/CONFIRMADA/EN_PROGRESO/COMPLETADA/CANCELADA/REAGENDADA): ");
                    String estado = sc.nextLine();
                    List<String> citas = manager.listarCitasPorEstado(estado);
                    if (citas.isEmpty()) System.out.println("No hay citas en ese estado.");
                    for (String s : citas) System.out.println(s);
                    break;
                case 4:
                    System.out.print("ID de la cita a reagendar: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Nueva fecha y hora (yyyy-MM-dd HH:mm): ");
                    String nf = sc.nextLine();
                    LocalDateTime nueva = LocalDateTime.parse(nf, fmt);
                    boolean ok = manager.reagendarCita(id, nueva);
                    if (ok) {
                        System.out.println("Reagendado con éxito.");
                    } else {
                        System.out.println("No se encontró la cita.");
                    }
                    break;
                case 5:
                    System.out.println("--- Nómina ---");
                    List<String> nom = manager.generarNomina();
                    for (String linea : nom) System.out.println(linea);
                    break;
                case 6:
                    System.out.println("--- Historial ---");
                    for (String r : manager.getHistorial().getRegistros()) System.out.println(r);
                    break;
                case 7:
                    System.out.println("--- Reporte General ---");
                    for (String rep : manager.obtenerReporteGeneral()) System.out.println(rep);
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}

