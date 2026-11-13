package SistemaVentas;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Inventario {
    private List<Producto> productos;
    private List<Venta> historialVentas;
    private final String ARCHIVO_PRODUCTOS = "productos.txt";
    private final String ARCHIVO_VENTAS = "historial_ventas.txt";

    public Inventario() {
        this.productos = new ArrayList<>();
        this.historialVentas = new ArrayList<>();
        cargarProductos();
        cargarHistorial();
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
        guardarProductos();
    }

    public boolean eliminarProducto(int indice) {
        if (indice >= 0 && indice < productos.size()) {
            productos.remove(indice);
            guardarProductos();
            return true;
        }
        return false;
    }

    public boolean existeIdORef(int id, String ref) {
        for (Producto p : productos) {
            if (p.getId() == id || p.getReferencia().equalsIgnoreCase(ref)) {
                return true;
            }
        }
        return false;
    }

    public void registrarVenta(Venta v) {
        historialVentas.add(v);
        guardarProductos();
        guardarVenta(v);
    }

    public List<Producto> getProductos() { return productos; }
    public List<Venta> getHistorialVentas() { return historialVentas; }

    public int obtenerTotalStock() {
        int total = 0;
        for (Producto p : productos) {
            total += p.getStock();
        }
        return total;
    }

    public void guardarProductos() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_PRODUCTOS))) {
            for (Producto p : productos) {
                bw.write(p.toArchivo());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error al guardar productos: " + e.getMessage());
        }
    }

    private void cargarProductos() {
        File file = new File(ARCHIVO_PRODUCTOS);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] datos = linea.split(";");
                if (datos.length == 6) {
                    int id = Integer.parseInt(datos[0]);
                    String ref = datos[1];
                    String nombre = datos[2];
                    double precio = Double.parseDouble(datos[3]);
                    int stock = Integer.parseInt(datos[4]);
                    String specs = datos[5];
                    productos.add(new Producto(id, ref, nombre, precio, stock, specs));
                }
            }
        } catch (Exception e) {
            System.err.println("Error al cargar productos: " + e.getMessage());
        }
    }

    private void guardarVenta(Venta v) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARCHIVO_VENTAS, true))) {
            bw.write(v.toArchivo());
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Error al guardar la venta: " + e.getMessage());
        }
    }

    private void cargarHistorial() {
        File file = new File(ARCHIVO_VENTAS);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] datos = linea.split(";");
                if (datos.length == 6) {
                    historialVentas.add(new Venta(datos[0], datos[1], datos[2], Integer.parseInt(datos[3]), Double.parseDouble(datos[4]), datos[5]));
                } else if (datos.length == 5) { // Compatibilidad con registros antiguos sin fecha
                    historialVentas.add(new Venta(datos[0], datos[1], datos[2], Integer.parseInt(datos[3]), Double.parseDouble(datos[4]), "Sin registro"));
                }
            }
        } catch (Exception e) {
            System.err.println("Error al cargar ventas: " + e.getMessage());
        }
    }
}