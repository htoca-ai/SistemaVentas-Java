package SistemaVentas;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Venta {
    private String cliente;
    private String referencia;
    private String producto;
    private int cantidad;
    private double total;
    private String fechaHora;

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // Constructor para una NUEVA venta (genera la fecha y hora actual automáticamente)
    public Venta(String cliente, String referencia, String producto, int cantidad, double total) {
        this.cliente = cliente;
        this.referencia = referencia;
        this.producto = producto;
        this.cantidad = cantidad;
        this.total = total;
        this.fechaHora = LocalDateTime.now().format(FORMATO_FECHA);
    }

    // Constructor para cargar ventas EXISTENTES desde el archivo de texto
    public Venta(String cliente, String referencia, String producto, int cantidad, double total, String fechaHora) {
        this.cliente = cliente;
        this.referencia = referencia;
        this.producto = producto;
        this.cantidad = cantidad;
        this.total = total;
        this.fechaHora = fechaHora;
    }

    public String getCliente() { return cliente; }
    public String getReferencia() { return referencia; }
    public String getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double getTotal() { return total; }
    public String getFechaHora() { return fechaHora; }

    public String toArchivo() {
        return cliente + ";" + referencia + ";" + producto + ";" + cantidad + ";" + total + ";" + fechaHora;
    }
}