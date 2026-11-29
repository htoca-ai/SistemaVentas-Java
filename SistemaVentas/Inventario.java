package SistemaVentas;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Producto> productos;
    private final String ARCHIVO_PRODUCTOS = "productos.txt";
    private final String ARCHIVO_VENTAS = "historial_ventas.txt";

    public Inventario() {
        this.productos = new ArrayList<>();
        cargarProductos();
    }

    public void cargarProductos() {
        productos.clear();
        File archivo = new File(ARCHIVO_PRODUCTOS);
        if (!archivo.exists()) {
            cargarCatalogoTecnologiaPorDefecto();
            guardarProductos();
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] d = linea.split(";");
                if (d.length >= 9) {
                    productos.add(new Producto(
                        d[0], d[1], d[2], d[3], d[4],
                        Double.parseDouble(d[5]),
                        Integer.parseInt(d[6]),
                        Integer.parseInt(d[7]),
                        d[8]
                    ));
                }
            }
        } catch (Exception e) {
            cargarCatalogoTecnologiaPorDefecto();
        }

        if (productos.isEmpty()) {
            cargarCatalogoTecnologiaPorDefecto();
            guardarProductos();
        }
    }

    private void cargarCatalogoTecnologiaPorDefecto() {
        productos.add(new Producto("TEC-01", "Portátil Gamer ASUS TUF F15", "ASUS", "Computadores",
                "Intel Core i7 • 16GB RAM • 512GB SSD • RTX 4050", 4200000, 15, 8, "/imagenes/laptop.png"));

        productos.add(new Producto("TEC-02", "Celular Samsung Galaxy S24 Ultra 256GB", "Samsung", "Celulares",
                "Pantalla 6.8\" AMOLED • Cámara 200MP • S-Pen incluido", 5100000, 10, 12, "/imagenes/celular.png"));

        productos.add(new Producto("TEC-03", "Audífonos Diadema Sony WH-1000XM5", "Sony", "Audio",
                "Cancelación de ruido activa • Batería 30h • Bluetooth 5.2", 1350000, 20, 15, "/imagenes/audifonos.png"));

        productos.add(new Producto("TEC-04", "Monitor Gamer Curvo LG UltraGear 27\"", "LG", "Computadores",
                "Resolución QHD • 165Hz • Tiempo respuesta 1ms • FreeSync", 1190000, 0, 6, "/imagenes/monitor.png"));

        productos.add(new Producto("TEC-05", "Teclado Mecánico Inalámbrico Logitech G Pro", "Logitech", "Accesorios",
                "Switches Tactile • Iluminación RGB Lightsync • Compacto", 580000, 12, 20, "/imagenes/teclado.png"));
    }

    public void guardarProductos() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_PRODUCTOS))) {
            for (Producto p : productos) {
                pw.println(p.toArchivoString());
            }
        } catch (IOException e) {
            System.err.println("Error guardando productos: " + e.getMessage());
        }
    }

    public void registrarVenta(Venta venta) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ARCHIVO_VENTAS, true))) {
            pw.println(venta.generarResumenRegistro());
        } catch (IOException e) {
            System.err.println("Error guardando venta: " + e.getMessage());
        }
        guardarProductos();
    }

    public List<String> leerHistorialVentas() {
        List<String> historial = new ArrayList<>();
        File f = new File(ARCHIVO_VENTAS);
        if (!f.exists()) return historial;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) historial.add(linea);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return historial;
    }

    public List<Producto> getProductos() { return productos; }

    public void agregarProducto(Producto p) {
        productos.add(p);
        guardarProductos();
    }

    public List<Producto> filtrar(String textoBusqueda, String categoria) {
        List<Producto> resultado = new ArrayList<>();
        String query = textoBusqueda.toLowerCase().trim();
        for (Producto p : productos) {
            boolean coincideCat = categoria.equals("Todas") || p.getCategoria().equalsIgnoreCase(categoria);
            boolean coincideTexto = query.isEmpty() ||
                    p.getNombre().toLowerCase().contains(query) ||
                    p.getMarca().toLowerCase().contains(query) ||
                    p.getEspecificaciones().toLowerCase().contains(query);
            if (coincideCat && coincideTexto) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}