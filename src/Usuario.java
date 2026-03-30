/**
 * Clase base Usuario
 */
public class Usuario {

    protected String nombre;
    protected String documento;

    public Usuario(String nombre, String documento) {
        this.nombre = nombre;
        this.documento = documento;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Documento: " + documento);
    }

    // 🔥 ESTE MÉTODO ES EL QUE FALTABA
    public String getDocumento() {
        return documento;
    }
}