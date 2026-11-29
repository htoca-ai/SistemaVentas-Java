package SistemaVentas;

public class Cliente extends Persona {
    private String direccion;
    private String telefono;

    public Cliente(String id, String nombre, String correo, String direccion, String telefono) {
        super(id, nombre, correo);
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }

    @Override
    public String obtenerRol() {
        return "CLIENTE";
    }
}