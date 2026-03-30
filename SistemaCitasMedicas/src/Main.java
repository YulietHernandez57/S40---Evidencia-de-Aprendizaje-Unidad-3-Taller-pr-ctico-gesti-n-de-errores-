import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Clase principal con menú interactivo y funcionalidades completas
 */
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SistemaClinica sistema = SistemaClinica.getInstancia();

        int opcion;

        do {
            System.out.println("\n--- SISTEMA DE CITAS MÉDICAS ---");
            System.out.println("📅 Hoy es: " + LocalDate.now());
            System.out.println("1. Registrar cita");
            System.out.println("2. Ver todas las citas");
            System.out.println("3. Buscar citas por documento");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            try {

                switch (opcion) {

                    case 1:
                        // DATOS PACIENTE
                        System.out.print("Nombre del paciente: ");
                        String nombre = sc.nextLine();

                        System.out.print("Documento: ");
                        String documento = sc.nextLine();

                        System.out.print("EPS: ");
                        String eps = sc.nextLine();

                        Paciente paciente = new Paciente(nombre, documento, eps);

                        // DATOS MÉDICO
                        System.out.print("Nombre del médico: ");
                        String nomMedico = sc.nextLine();

                        System.out.print("Especialidad: ");
                        String especialidad = sc.nextLine();

                        Medico medico = new Medico(nomMedico, especialidad);

                        // VALIDACIÓN DE FECHA
                        LocalDate fecha = null;
                        boolean fechaValida = false;

                        while (!fechaValida) {
                            System.out.print("Ingrese la fecha de la cita (YYYY-MM-DD): ");
                            String fechaTexto = sc.nextLine();

                            try {
                                fecha = LocalDate.parse(fechaTexto);

                                if (fecha.isBefore(LocalDate.now())) {
                                    System.out.println("❌ No puedes agendar citas en fechas pasadas.");
                                } else {
                                    fechaValida = true;
                                }

                            } catch (DateTimeParseException e) {
                                System.out.println("⚠️ Formato inválido. Ejemplo correcto: 2026-05-20");
                            }
                        }

                        // CREAR CITA
                        Cita cita = CitaFactory.crearCita(paciente, medico, fecha);
                        sistema.agregarCita(cita);

                        System.out.println("✅ Cita registrada correctamente");
                        break;

                    case 2:
                        System.out.println("\n📋 LISTA DE CITAS:");

                        if (sistema.getCitas().isEmpty()) {
                            System.out.println("No hay citas registradas.");
                        } else {
                            sistema.getCitas()
                                    .stream()
                                    .forEach(c -> c.mostrarCita());
                        }

                        break;

                    case 3:
                        // 🔍 BUSCAR CON FILTER()
                        System.out.print("Ingrese documento del paciente a buscar: ");
                        String docBuscar = sc.nextLine();

                        System.out.println("\n🔎 RESULTADOS:");

                        sistema.getCitas()
                                .stream()
                                .filter(c -> c.getPaciente().getDocumento().equals(docBuscar))
                                .forEach(c -> c.mostrarCita());

                        break;

                    case 4:
                        System.out.println("👋 Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("❌ Opción inválida");
                }

            } catch (Exception e) {
                System.out.println("⚠️ Error en la entrada de datos.");
                sc.nextLine();
            }

        } while (opcion != 4);

        sc.close();
    }
}