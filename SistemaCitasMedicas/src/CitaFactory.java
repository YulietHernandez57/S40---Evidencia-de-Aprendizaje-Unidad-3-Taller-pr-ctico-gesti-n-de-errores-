import java.time.LocalDate;

/**
 * Factory para crear citas
 */
public class CitaFactory {

    public static Cita crearCita(Paciente paciente, Medico medico, LocalDate fecha) {
        return new Cita(paciente, medico, fecha);
    }
}