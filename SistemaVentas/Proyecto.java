package SistemaVentas;

import javax.swing.SwingUtilities;

public class Proyecto {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Inventario inventario = new Inventario();
            
            // Si el archivo productos.txt está vacío, carga el catálogo inicial
            if (inventario.getProductos().isEmpty()) {
                inventario.agregarProducto(new Producto(101, "REF-LAP01", "Laptop Dell Inspiron 15", 3500000, 10, "16GB RAM, 512GB SSD"));
                inventario.agregarProducto(new Producto(102, "REF-MOU02", "Mouse Logitech MX Master 3S", 450000, 50, "Inalámbrico, 8000 DPI"));
                inventario.agregarProducto(new Producto(103, "REF-TEC03", "Teclado Mecánico Redragon", 220000, 30, "RGB, Switches Blue"));
                inventario.agregarProducto(new Producto(104, "REF-MON04", "Monitor LG 27'' FHD", 890000, 15, "144Hz, IPS, 1ms"));
            }

            Administrador admin = new Administrador("Admin General", "12345", "admin123");
            
            // Abre directamente la tienda pública
            new VentanaTienda(inventario, admin).setVisible(true);
        });
    }
}