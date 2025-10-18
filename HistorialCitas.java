import java.util.ArrayList;
import java.util.List;

/**
 * HistorialCitas
 * Mantiene un registro de eventos (reagendamientos y cambios de estado).
 */
public class HistorialCitas {
    private List<String> registros;

    public HistorialCitas() {
        registros = new ArrayList<>();
    }

    public void agregarRegistro(String registro) {
        registros.add(registro);
    }

    public List<String> getRegistros() {
        return new ArrayList<>(registros);
    }

    // para uso interno (Main imprime si lo desea)
    public String toStringCompleto() {
        StringBuilder sb = new StringBuilder();
        for (String r : registros) {
            sb.append(r).append("\\n");
        }
        return sb.toString();
    }
}


