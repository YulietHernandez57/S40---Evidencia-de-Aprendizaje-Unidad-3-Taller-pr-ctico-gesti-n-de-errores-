/**
 * Clase Medico
 */
public class Medico {

    private String nombre;
    private String especialidad;

    public Medico(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public void mostrarInfo() {
        System.out.println("Médico: " + nombre);
        System.out.println("Especialidad: " + especialidad);
    }

    public String getNombre() {
        return nombre;
    }
}