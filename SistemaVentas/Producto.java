package SistemaVentas;

public class Producto {
    private String codigo;
    private String nombre;
    private String marca;
    private String categoria;
    private String especificaciones;
    private double precio;
    private int descuento; // Porcentaje 0 - 100
    private int stock;
    private String rutaImagen;

    // Constructor completo (Tecnología estilo Alkomprar)
    public Producto(String codigo, String nombre, String marca, String categoria,
                    String especificaciones, double precio, int descuento, int stock, String rutaImagen) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.marca = marca;
        this.categoria = categoria;
        this.especificaciones = especificaciones;
        this.precio = precio;
        this.descuento = descuento;
        this.stock = stock;
        this.rutaImagen = rutaImagen;
    }

    // Constructor sobrecargado por compatibilidad básica
    public Producto(String codigo, String nombre, double precio, int stock) {
        this(codigo, nombre, "Genérica", "Accesorios", "Estándar", precio, 0, stock, "/imagenes/default.png");
    }

    public double getPrecioFinal() {
        if (descuento > 0 && descuento <= 100) {
            return precio - (precio * descuento / 100.0);
        }
        return precio;
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getMarca() { return marca; }
    public String getCategoria() { return categoria; }
    public String getEspecificaciones() { return especificaciones; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    public int getDescuento() { return descuento; }
    public void setDescuento(int descuento) { this.descuento = descuento; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getRutaImagen() { return rutaImagen; }
    public void setRutaImagen(String rutaImagen) { this.rutaImagen = rutaImagen; }

    public String toArchivoString() {
        return codigo + ";" + nombre + ";" + marca + ";" + categoria + ";" +
               especificaciones + ";" + precio + ";" + descuento + ";" + stock + ";" + rutaImagen;
    }
}