package SistemaVentas;

public class Administrador extends Persona {
    private String usuario;
    private String clave;

    public Administrador(String id, String nombre, String correo, String usuario, String clave) {
        super(id, nombre, correo);
        this.usuario = usuario;
        this.clave = clave;
    }

    public boolean autenticar(String user, String pass) {
        return this.usuario.equals(user) && this.clave.equals(pass);
    }

    @Override
    public String obtenerRol() {
        return "ADMINISTRADOR";
    }
}