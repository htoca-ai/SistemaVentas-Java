package SistemaVentas;

public class Cliente extends Persona {
    private String contrasena;
    private String correo;
    private String direccion;

    public Cliente(String nombre, String documento, String contrasena, String correo, String direccion) {
        super(nombre, documento);
        this.contrasena = contrasena;
        this.correo = correo;
        this.direccion = direccion;
    }

    public String getContrasena() { return contrasena; }
    public String getCorreo() { return correo; }
    public String getDireccion() { return direccion; }

    @Override
    public void mostrarInformacion() {
        System.out.println("Cliente: " + getNombre() + " | Doc: " + getDocumento());
    }
}