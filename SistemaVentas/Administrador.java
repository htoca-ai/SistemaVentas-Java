package SistemaVentas;


public class Administrador extends Persona {
    private String contrasena;

    public Administrador(String nombre, String documento, String contrasena) {
        super(nombre, documento);
        this.contrasena = contrasena;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Administrador: " + getNombre() + " | Doc: " + getDocumento());
    }
}