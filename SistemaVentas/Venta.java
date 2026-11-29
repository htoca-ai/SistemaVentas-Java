package SistemaVentas;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class Venta {
    private String idFactura;
    private LocalDateTime fechaHora;
    private Cliente cliente;
    private String metodoPago;
    private Map<Producto, Integer> items;
    private double totalPagado;

    public Venta(String idFactura, Cliente cliente, String metodoPago, Map<Producto, Integer> items, double totalPagado) {
        this.idFactura = idFactura;
        this.fechaHora = LocalDateTime.now();
        this.cliente = cliente;
        this.metodoPago = metodoPago;
        this.items = items;
        this.totalPagado = totalPagado;
    }

    public String generarResumenRegistro() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        StringBuilder sb = new StringBuilder();
        sb.append(idFactura).append(" | ")
          .append(fechaHora.format(fmt)).append(" | ")
          .append("Cliente: ").append(cliente.getNombre()).append(" (").append(cliente.getId()).append(") | ")
          .append("Pago: ").append(metodoPago).append(" | ")
          .append("Total: $").append(String.format("%,.0f", totalPagado)).append(" | ")
          .append("Productos: ");

        for (Map.Entry<Producto, Integer> entry : items.entrySet()) {
            sb.append(entry.getKey().getNombre())
              .append(" (x").append(entry.getValue()).append("), ");
        }
        return sb.toString();
    }
}