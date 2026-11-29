package SistemaVentas;

import java.awt.*;
import java.util.Map;
import java.util.UUID;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class VentanaCliente extends JDialog {
    private VentanaTienda ventanaPadre;
    private Inventario inventario;
    private Map<Producto, Integer> carrito;
    private DefaultTableModel modeloTabla;
    private JLabel lblTotal;
    private JTextField txtNombre, txtDocumento, txtCorreo, txtDireccion, txtTelefono;
    private JComboBox<String> cmbMetodoPago;

    public VentanaCliente(VentanaTienda padre, Inventario inventario, Map<Producto, Integer> carrito) {
        super(padre, "Finalizar Compra - Carrito de Compras", true);
        this.ventanaPadre = padre;
        this.inventario = inventario;
        this.carrito = carrito;

        setSize(750, 520);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout(10, 10));

        construirTablaCarrito();
        construirFormularioCliente();
        cargarDatosCarrito();
    }

    private void estilizarBoton(JButton boton, Color fondo, Color texto) {
        boton.setBackground(fondo);
        boton.setForeground(texto);
        boton.setOpaque(true);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void construirTablaCarrito() {
        String[] columnas = {"Producto", "Precio Unit.", "Cant.", "Subtotal"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable tabla = new JTable(modeloTabla);
        tabla.setRowHeight(25);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    private void construirFormularioCliente() {
        JPanel panelSur = new JPanel(new BorderLayout(10, 10));
        panelSur.setBorder(new EmptyBorder(10, 15, 15, 15));

        lblTotal = new JLabel("Total a Pagar (IVA incluido): $0", SwingConstants.RIGHT);
        lblTotal.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTotal.setForeground(new Color(225, 0, 0));
        panelSur.add(lblTotal, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(3, 4, 8, 8));
        txtNombre = new JTextField();
        txtDocumento = new JTextField();
        txtCorreo = new JTextField();
        txtDireccion = new JTextField();
        txtTelefono = new JTextField();
        cmbMetodoPago = new JComboBox<>(new String[]{"Tarjeta Crédito / Débito", "PSE / Nequi", "Efectivo Contraentrega"});

        form.add(new JLabel("Nombre Completo:")); form.add(txtNombre);
        form.add(new JLabel("Cédula / NIT:"));     form.add(txtDocumento);
        form.add(new JLabel("Correo:"));           form.add(txtCorreo);
        form.add(new JLabel("Teléfono:"));         form.add(txtTelefono);
        form.add(new JLabel("Dirección Envío:"));  form.add(txtDireccion);
        form.add(new JLabel("Método de Pago:"));   form.add(cmbMetodoPago);
        panelSur.add(form, BorderLayout.CENTER);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));

        JButton btnVaciar = new JButton("Vaciar Carrito");
        btnVaciar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnVaciar.setPreferredSize(new Dimension(140, 35));
        estilizarBoton(btnVaciar, new Color(100, 100, 100), Color.WHITE);
        btnVaciar.addActionListener(e -> {
            carrito.clear();
            ventanaPadre.actualizarContadorCarrito();
            dispose();
        });

        JButton btnConfirmar = new JButton("Confirmar y Pagar");
        btnConfirmar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnConfirmar.setPreferredSize(new Dimension(180, 35));
        estilizarBoton(btnConfirmar, new Color(0, 150, 36), Color.WHITE);
        btnConfirmar.addActionListener(e -> procesarCompra());

        botones.add(btnVaciar);
        botones.add(btnConfirmar);
        panelSur.add(botones, BorderLayout.SOUTH);

        add(panelSur, BorderLayout.SOUTH);
    }

    private void cargarDatosCarrito() {
        modeloTabla.setRowCount(0);
        double total = 0;
        for (Map.Entry<Producto, Integer> entry : carrito.entrySet()) {
            Producto p = entry.getKey();
            int cant = entry.getValue();
            double sub = p.getPrecioFinal() * cant;
            total += sub;
            modeloTabla.addRow(new Object[]{
                p.getNombre(),
                "$" + String.format("%,.0f", p.getPrecioFinal()),
                cant,
                "$" + String.format("%,.0f", sub)
            });
        }
        lblTotal.setText("Total a Pagar (IVA incluido): $" + String.format("%,.0f", total));
    }

    private void procesarCompra() {
        if (txtNombre.getText().trim().isEmpty() || txtDocumento.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingresa tu nombre y documento.");
            return;
        }

        double total = 0;
        for (Map.Entry<Producto, Integer> entry : carrito.entrySet()) {
            Producto p = entry.getKey();
            int cant = entry.getValue();
            p.setStock(p.getStock() - cant);
            total += p.getPrecioFinal() * cant;
        }

        Cliente cliente = new Cliente(
            txtDocumento.getText().trim(),
            txtNombre.getText().trim(),
            txtCorreo.getText().trim(),
            txtDireccion.getText().trim(),
            txtTelefono.getText().trim()
        );

        String idFactura = "FAC-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        Venta venta = new Venta(idFactura, cliente, (String) cmbMetodoPago.getSelectedItem(), carrito, total);
        inventario.registrarVenta(venta);

        JOptionPane.showMessageDialog(this, "¡Compra exitosa!\nFactura: " + idFactura + "\nGracias por comprar en ALKOTECH.");
        carrito.clear();
        ventanaPadre.actualizarContadorCarrito();
        ventanaPadre.refrescarCatalogo();
        dispose();
    }
}