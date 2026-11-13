package SistemaVentas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class VentanaAdmin extends JFrame implements ActionListener {

    private JPanel panel;
    private JLabel lblTotalStock;
    private JList<String> listaProductosUI;
    private DefaultListModel<String> modeloLista;
    private JScrollPane scrollLista;
    private JTextField campoNuevoPrecio;
    private JButton btnActualizarPrecio, btnAgregarProducto, btnEliminarProducto, btnVerHistorial, btnCerrarSesion;

    private Inventario inventario;
    private Administrador admin;

    public VentanaAdmin(Administrador admin, Inventario inventario) {
        this.admin = admin;
        this.inventario = inventario;

        setTitle("Panel de Administración - Cuentas Privadas");
        setSize(670, 530);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        iniciarComponentes();
        cargarDatosInventario();
    }

    private void iniciarComponentes() {
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(235, 240, 245));
        getContentPane().add(panel);

        JLabel lblTitulo = new JLabel("PANEL DE ADMINISTRACIÓN");
        lblTitulo.setBounds(200, 15, 300, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(30, 50, 100));
        panel.add(lblTitulo);

        lblTotalStock = new JLabel("Total unidades en stock: " + inventario.obtenerTotalStock());
        lblTotalStock.setBounds(30, 55, 300, 25);
        lblTotalStock.setFont(new Font("Arial", Font.BOLD, 13));
        panel.add(lblTotalStock);

        modeloLista = new DefaultListModel<>();
        listaProductosUI = new JList<>(modeloLista);

        scrollLista = new JScrollPane(listaProductosUI);
        scrollLista.setBounds(30, 85, 595, 200);
        panel.add(scrollLista);

        JLabel lblNuevoPrecio = new JLabel("Nuevo precio (COP):");
        lblNuevoPrecio.setBounds(30, 305, 130, 25);
        lblNuevoPrecio.setFont(new Font("Arial", Font.PLAIN, 12));
        panel.add(lblNuevoPrecio);

        campoNuevoPrecio = new JTextField();
        campoNuevoPrecio.setBounds(165, 305, 100, 25);
        panel.add(campoNuevoPrecio);

        btnActualizarPrecio = new JButton("Actualizar Precio");
        btnActualizarPrecio.setBounds(275, 305, 140, 25);
        btnActualizarPrecio.setBackground(new Color(46, 139, 87));
        btnActualizarPrecio.setForeground(Color.WHITE);
        btnActualizarPrecio.addActionListener(this);
        panel.add(btnActualizarPrecio);

        btnAgregarProducto = new JButton("+ Agregar");
        btnAgregarProducto.setBounds(30, 350, 130, 35);
        btnAgregarProducto.setBackground(new Color(70, 130, 180));
        btnAgregarProducto.setForeground(Color.WHITE);
        btnAgregarProducto.setFont(new Font("Arial", Font.BOLD, 12));
        btnAgregarProducto.addActionListener(this);
        panel.add(btnAgregarProducto);

        btnEliminarProducto = new JButton("- Eliminar");
        btnEliminarProducto.setBounds(170, 350, 130, 35);
        btnEliminarProducto.setBackground(new Color(205, 92, 92));
        btnEliminarProducto.setForeground(Color.WHITE);
        btnEliminarProducto.setFont(new Font("Arial", Font.BOLD, 12));
        btnEliminarProducto.addActionListener(this);
        panel.add(btnEliminarProducto);

        btnVerHistorial = new JButton("Ver Ventas");
        btnVerHistorial.setBounds(310, 350, 140, 35);
        btnVerHistorial.setBackground(new Color(106, 90, 205));
        btnVerHistorial.setForeground(Color.WHITE);
        btnVerHistorial.setFont(new Font("Arial", Font.BOLD, 12));
        btnVerHistorial.addActionListener(this);
        panel.add(btnVerHistorial);

        btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.setBounds(460, 350, 165, 35);
        btnCerrarSesion.setBackground(new Color(128, 0, 0));
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.setFont(new Font("Arial", Font.BOLD, 12));
        btnCerrarSesion.addActionListener(this);
        panel.add(btnCerrarSesion);
    }

    private void cargarDatosInventario() {
        modeloLista.clear();
        for (Producto p : inventario.getProductos()) {
            String item = "Ref: " + p.getReferencia() + " | " + p.getNombre() + 
                          " | $ " + String.format("%,.0f", p.getPrecio()) + " COP" +
                          " | Stock: " + p.getStock() + " uds | Spec: " + p.getEspecificaciones();
            modeloLista.addElement(item);
        }
        lblTotalStock.setText("Total unidades en stock: " + inventario.obtenerTotalStock());
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnActualizarPrecio) {
            int indice = listaProductosUI.getSelectedIndex();
            if (indice >= 0) {
                try {
                    double nuevoPrecio = Double.parseDouble(campoNuevoPrecio.getText().trim());
                    if (nuevoPrecio <= 0) {
                        JOptionPane.showMessageDialog(this, "El precio debe ser mayor a cero.", "Error", JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    Producto prod = inventario.getProductos().get(indice);
                    prod.setPrecio(nuevoPrecio);
                    inventario.guardarProductos();
                    cargarDatosInventario();
                    campoNuevoPrecio.setText("");
                    JOptionPane.showMessageDialog(this, "¡Precio actualizado!");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Ingrese un valor numérico válido.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un producto primero.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } else if (e.getSource() == btnAgregarProducto) {
            agregarNuevoProducto();
        } else if (e.getSource() == btnEliminarProducto) {
            int indice = listaProductosUI.getSelectedIndex();
            if (indice >= 0) {
                int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    inventario.eliminarProducto(indice);
                    cargarDatosInventario();
                    JOptionPane.showMessageDialog(this, "Producto eliminado.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Seleccione un producto para eliminar.", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
        } else if (e.getSource() == btnVerHistorial) {
            mostrarTablaHistorial();
        } else if (e.getSource() == btnCerrarSesion) {
            new VentanaLogin(inventario, admin, new Cliente("Juan Pérez", "67890", "cliente123", "juan@mail.com", "Calle 10")).setVisible(true);
            dispose();
        }
    }

    private void agregarNuevoProducto() {
        try {
            String idStr = JOptionPane.showInputDialog(this, "Ingrese ID (Número):");
            if (idStr == null) return;
            int id = Integer.parseInt(idStr.trim());

            String ref = JOptionPane.showInputDialog(this, "Ingrese Referencia (ej. REF-105):");
            if (ref == null || ref.trim().isEmpty()) return;

            String nom = JOptionPane.showInputDialog(this, "Ingrese Nombre del Producto:");
            if (nom == null || nom.trim().isEmpty()) return;

            String precStr = JOptionPane.showInputDialog(this, "Ingrese Precio en COP:");
            if (precStr == null) return;
            double prec = Double.parseDouble(precStr.trim());

            String stockStr = JOptionPane.showInputDialog(this, "Ingrese Stock Inicial:");
            if (stockStr == null) return;
            int stock = Integer.parseInt(stockStr.trim());

            String specs = JOptionPane.showInputDialog(this, "Ingrese Especificaciones Técnicas:");
            if (specs == null) specs = "N/A";

            if (inventario.existeIdORef(id, ref)) {
                JOptionPane.showMessageDialog(this, "El ID o la Referencia ya existen.", "Error de Duplicado", JOptionPane.ERROR_MESSAGE);
                return;
            }

            inventario.agregarProducto(new Producto(id, ref, nom, prec, stock, specs));
            cargarDatosInventario();
            JOptionPane.showMessageDialog(this, "¡Producto agregado con éxito!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Formato de número inválido para ID, precio o stock.", "Error de Entrada", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarTablaHistorial() {
        String[] columnas = {"Fecha y Hora", "Cliente", "Referencia", "Producto", "Cant.", "Total (COP)"};
        DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };

        if (inventario.getHistorialVentas().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay ventas registradas aún en el sistema.", "Historial Vacío", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        for (Venta v : inventario.getHistorialVentas()) {
            modeloTabla.addRow(new Object[]{
                v.getFechaHora(),
                v.getCliente(),
                v.getReferencia(),
                v.getProducto(),
                v.getCantidad(),
                "$ " + String.format("%,.0f", v.getTotal()) + " COP"
            });
        }

        JTable tablaVentas = new JTable(modeloTabla);
        tablaVentas.setRowHeight(22);
        
        // Ajustamos anchos de columnas
        tablaVentas.getColumnModel().getColumn(0).setPreferredWidth(140); // Fecha y Hora
        tablaVentas.getColumnModel().getColumn(1).setPreferredWidth(100); // Cliente
        tablaVentas.getColumnModel().getColumn(2).setPreferredWidth(90);  // Referencia
        tablaVentas.getColumnModel().getColumn(3).setPreferredWidth(140); // Producto
        tablaVentas.getColumnModel().getColumn(4).setPreferredWidth(40);  // Cantidad
        tablaVentas.getColumnModel().getColumn(5).setPreferredWidth(110); // Total

        JScrollPane scrollPane = new JScrollPane(tablaVentas);
        scrollPane.setPreferredSize(new java.awt.Dimension(650, 260));

        JOptionPane.showMessageDialog(this, scrollPane, "Historial de Ventas Registradas", JOptionPane.PLAIN_MESSAGE);
    }
}