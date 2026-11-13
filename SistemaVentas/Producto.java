package SistemaVentas;

public class Producto {
    private int id;
    private String referencia;
    private String nombre;
    private double precio;
    private int stock;
    private String especificaciones;
    private String imagenPath;

    // Constructor de 6 parámetros (compatibilidad con Proyecto.java y VentanaAdmin.java)
    public Producto(int id, String referencia, String nombre, double precio, int stock, String especificaciones) {
        this(id, referencia, nombre, precio, stock, especificaciones, "imagenes/sin_foto.png");
    }

    // Constructor de 7 parámetros (para productos con ruta de imagen específica)
    public Producto(int id, String referencia, String nombre, double precio, int stock, String especificaciones, String imagenPath) {
        this.id = id;
        this.referencia = referencia;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.especificaciones = especificaciones;
        this.imagenPath = imagenPath;
    }

    public int getId() { return id; }
    public String getReferencia() { return referencia; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getEspecificaciones() { return especificaciones; }
    public String getImagenPath() { return imagenPath; }
    public void setImagenPath(String imagenPath) { this.imagenPath = imagenPath; }

    public String toArchivo() {
        return id + ";" + referencia + ";" + nombre + ";" + precio + ";" + stock + ";" + especificaciones;
    }
}