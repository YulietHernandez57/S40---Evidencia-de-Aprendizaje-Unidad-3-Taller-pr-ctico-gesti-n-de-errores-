import java.time.LocalDate;

public class Cita {

    private Paciente paciente;
    private Medico medico;
    private LocalDate fecha;

    public Cita(Paciente paciente, Medico medico, LocalDate fecha) {
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
    }

    public void mostrarCita() {
        System.out.println("\n--- CITA MÉDICA ---");
        paciente.mostrarInfo();
        medico.mostrarInfo();
        System.out.println("Fecha: " + fecha);
    }

    public Paciente getPaciente() {
        return paciente;
    }
}