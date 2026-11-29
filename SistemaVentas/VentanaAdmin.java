package SistemaVentas;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class VentanaAdmin extends JDialog {
    private VentanaTienda ventanaTienda;
    private Inventario inventario;
    private DefaultTableModel modelo;
    private JTextField txtCod, txtNom, txtMarca, txtSpecs, txtPrecio, txtDesc, txtStock;
    private JComboBox<String> cmbCat, cmbImagen;

    public VentanaAdmin(VentanaTienda padre, Inventario inventario) {
        super(padre, "Panel de Gestión de Inventario - ALKOTECH", true);
        this.ventanaTienda = padre;
        this.inventario = inventario;

        setSize(940, 560);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout(10, 10));

        // Tabla superior
        String[] cols = {"Código", "Producto", "Marca", "Categoría", "Precio", "Desc %", "Stock", "Imagen"};
        modelo = new DefaultTableModel(cols, 0);
        JTable tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // Formulario inferior para agregar nuevos productos tecnológicos
        JPanel panelForm = new JPanel(new GridLayout(3, 6, 8, 8));
        panelForm.setBorder(new EmptyBorder(10, 15, 10, 15));

        txtCod = new JTextField();
        txtNom = new JTextField();
        txtMarca = new JTextField();
        cmbCat = new JComboBox<>(new String[]{"Computadores", "Celulares", "Audio", "Accesorios"});
        txtSpecs = new JTextField();
        txtPrecio = new JTextField();
        txtDesc = new JTextField("0");
        txtStock = new JTextField();
        cmbImagen = new JComboBox<>(new String[]{
            "/imagenes/laptop.png",
            "/imagenes/celular.png",
            "/imagenes/audifonos.png",
            "/imagenes/monitor.png",
            "/imagenes/teclado.png"
        });
        cmbImagen.setEditable(true);

        panelForm.add(new JLabel("Código:"));      panelForm.add(txtCod);
        panelForm.add(new JLabel("Nombre:"));      panelForm.add(txtNom);
        panelForm.add(new JLabel("Marca:"));       panelForm.add(txtMarca);
        panelForm.add(new JLabel("Categoría:"));   panelForm.add(cmbCat);
        panelForm.add(new JLabel("Precio ($):"));  panelForm.add(txtPrecio);
        panelForm.add(new JLabel("Descuento %:")); panelForm.add(txtDesc);
        panelForm.add(new JLabel("Stock:"));       panelForm.add(txtStock);
        panelForm.add(new JLabel("Specs:"));       panelForm.add(txtSpecs);
        panelForm.add(new JLabel("Imagen (.png):")); panelForm.add(cmbImagen);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 10));

        JButton btnHistorial = new JButton("Ver Historial de Ventas");
        btnHistorial.setBackground(new Color(45, 45, 45));
        btnHistorial.setForeground(Color.WHITE);
        btnHistorial.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnHistorial.setOpaque(true);
        btnHistorial.setBorderPainted(false);
        btnHistorial.setFocusPainted(false);
        btnHistorial.setPreferredSize(new Dimension(200, 35));
        btnHistorial.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnHistorial.addActionListener(e -> new VentanaHistorial(this, inventario).setVisible(true));

        JButton btnGuardar = new JButton("Agregar Producto al Catálogo");
        btnGuardar.setBackground(new Color(0, 150, 36));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnGuardar.setOpaque(true);
        btnGuardar.setBorderPainted(false);
        btnGuardar.setFocusPainted(false);
        btnGuardar.setPreferredSize(new Dimension(235, 35));
        btnGuardar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnGuardar.addActionListener(e -> guardarNuevoProducto());

        panelBotones.add(btnHistorial);
        panelBotones.add(btnGuardar);

        JPanel sur = new JPanel(new BorderLayout());
        sur.add(panelForm, BorderLayout.CENTER);
        sur.add(panelBotones, BorderLayout.SOUTH);
        add(sur, BorderLayout.SOUTH);

        cargarTabla();
    }

    private void cargarTabla() {
        modelo.setRowCount(0);
        for (Producto p : inventario.getProductos()) {
            modelo.addRow(new Object[]{
                p.getCodigo(), p.getNombre(), p.getMarca(), p.getCategoria(),
                p.getPrecio(), p.getDescuento() + "%", p.getStock(), p.getRutaImagen()
            });
        }
    }

    private void guardarNuevoProducto() {
        try {
            Producto nuevo = new Producto(
                txtCod.getText().trim(),
                txtNom.getText().trim(),
                txtMarca.getText().trim(),
                (String) cmbCat.getSelectedItem(),
                txtSpecs.getText().trim(),
                Double.parseDouble(txtPrecio.getText().trim()),
                Integer.parseInt(txtDesc.getText().trim()),
                Integer.parseInt(txtStock.getText().trim()),
                cmbImagen.getSelectedItem().toString().trim()
            );
            inventario.agregarProducto(nuevo);
            cargarTabla();
            ventanaTienda.refrescarCatalogo();
            JOptionPane.showMessageDialog(this, "Producto agregado y sincronizado en productos.txt");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Verifica que Precio, Descuento y Stock sean valores numéricos.");
        }
    }
}