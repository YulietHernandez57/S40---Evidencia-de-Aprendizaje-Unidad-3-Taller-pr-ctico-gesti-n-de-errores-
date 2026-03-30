/**
 * Clase Paciente que hereda de Usuario
 */
public class Paciente extends Usuario {

    private String eps;

    public Paciente(String nombre, String documento, String eps) {
        super(nombre, documento);
        this.eps = eps;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("EPS: " + eps);
    }
}