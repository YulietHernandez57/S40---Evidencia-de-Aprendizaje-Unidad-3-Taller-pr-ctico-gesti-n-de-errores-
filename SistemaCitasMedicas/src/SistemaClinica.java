import java.util.ArrayList;
import java.util.List;

/**
 * Singleton que gestiona las citas
 */
public class SistemaClinica {

    private static SistemaClinica instancia;
    private List<Cita> citas;

    private SistemaClinica() {
        citas = new ArrayList<>();
    }

    public static SistemaClinica getInstancia() {
        if (instancia == null) {
            instancia = new SistemaClinica();
        }
        return instancia;
    }

    public void agregarCita(Cita cita) {
        citas.add(cita);
    }

    public List<Cita> getCitas() {
        return citas;
    }
}