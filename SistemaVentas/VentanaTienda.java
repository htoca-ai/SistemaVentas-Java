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
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

public class VentanaTienda extends JFrame implements ActionListener {

    private JPanel panel;
    private JList<String> listaProductosUI;
    private DefaultListModel<String> modeloLista;
    private JScrollPane scrollLista;
    private JTextField campoCantidad;
    private JButton btnComprar, btnAccesoAdmin;

    private Inventario inventario;
    private Administrador admin;

    public VentanaTienda(Inventario inventario, Administrador admin) {
        this.inventario = inventario;
        this.admin = admin;

        setTitle("Tienda en Línea - Catálogo de Productos");
        setSize(650, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        iniciarComponentes();
        cargarProductos();
    }

    private void iniciarComponentes() {
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 247, 250));
        getContentPane().add(panel);

        JLabel lblBienvenida = new JLabel("¡Bienvenido a Nuestra Tienda!");
        lblBienvenida.setBounds(30, 20, 400, 30);
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 18));
        lblBienvenida.setForeground(new Color(40, 70, 120));
        panel.add(lblBienvenida);

        btnAccesoAdmin = new JButton("Modo Admin");
        btnAccesoAdmin.setBounds(480, 20, 125, 25);
        btnAccesoAdmin.setBackground(new Color(70, 130, 180));
        btnAccesoAdmin.setForeground(Color.WHITE);
        btnAccesoAdmin.setFont(new Font("Arial", Font.BOLD, 11));
        btnAccesoAdmin.addActionListener(this);
        panel.add(btnAccesoAdmin);

        JLabel lblSubtitulo = new JLabel("Catálogo de Productos Disponibles:");
        lblSubtitulo.setBounds(30, 60, 300, 20);
        lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(lblSubtitulo);

        modeloLista = new DefaultListModel<>();
        listaProductosUI = new JList<>(modeloLista);

        scrollLista = new JScrollPane(listaProductosUI);
        scrollLista.setBounds(30, 90, 575, 220);
        panel.add(scrollLista);

        JLabel lblCantidad = new JLabel("Cantidad a comprar:");
        lblCantidad.setBounds(30, 330, 140, 25);
        lblCantidad.setFont(new Font("Arial", Font.PLAIN, 13));
        panel.add(lblCantidad);

        campoCantidad = new JTextField("1");
        campoCantidad.setBounds(170, 330, 60, 25);
        panel.add(campoCantidad);

        btnComprar = new JButton("Realizar Compra");
        btnComprar.setBounds(250, 330, 160, 28);
        btnComprar.setBackground(new Color(40, 167, 69));
        btnComprar.setForeground(Color.WHITE);
        btnComprar.setFont(new Font("Arial", Font.BOLD, 12));
        btnComprar.addActionListener(this);
        panel.add(btnComprar);
    }

    public void cargarProductos() {
        modeloLista.clear();
        for (Producto p : inventario.getProductos()) {
            String item = "[" + p.getReferencia() + "] " + p.getNombre() +
                          " | $" + String.format("%,.0f", p.getPrecio()) + " COP" +
                          " | Stock: " + p.getStock() + " uds" +
                          " | (" + p.getEspecificaciones() + ")";
            modeloLista.addElement(item);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnComprar) {
            int indice = listaProductosUI.getSelectedIndex();

            if (indice < 0) {
                JOptionPane.showMessageDialog(this, "Por favor, seleccione un producto de la lista haciéndole clic.", "Selección Requerida", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int cantidad = Integer.parseInt(campoCantidad.getText().trim());
                Producto prod = inventario.getProductos().get(indice);

                if (cantidad <= 0) {
                    JOptionPane.showMessageDialog(this, "Ingrese una cantidad válida mayor a cero.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (cantidad > prod.getStock()) {
                    JOptionPane.showMessageDialog(this, "Stock insuficiente. Disponibles: " + prod.getStock(), "Error de Stock", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // SOLICITUD DE DATOS AL MOMENTO DE COMPRAR (CheckOut)
                String nombreCliente = JOptionPane.showInputDialog(this, "Ingrese su Nombre Completo para la Factura:");
                if (nombreCliente == null || nombreCliente.trim().isEmpty()) return;

                String documentoCliente = JOptionPane.showInputDialog(this, "Ingrese su Documento de Identidad / Cédula:");
                if (documentoCliente == null || documentoCliente.trim().isEmpty()) return;

                double total = prod.getPrecio() * cantidad;

                // Descuento de stock y registro con fecha/hora
                prod.setStock(prod.getStock() - cantidad);
                Venta venta = new Venta(nombreCliente.trim(), prod.getReferencia(), prod.getNombre(), cantidad, total);
                inventario.registrarVenta(venta);

                // Refresca la lista
                cargarProductos();

                String factura = "--- FACTURA ELECTRÓNICA DE COMPRA ---\n" +
                                 "Fecha y Hora: " + venta.getFechaHora() + "\n" +
                                 "Cliente: " + nombreCliente + " (Doc: " + documentoCliente + ")\n" +
                                 "Referencia: " + prod.getReferencia() + "\n" +
                                 "Producto: " + prod.getNombre() + "\n" +
                                 "Cantidad: " + cantidad + "\n" +
                                 "Total Pagado: $" + String.format("%,.0f", total) + " COP";

                JOptionPane.showMessageDialog(this, factura, "¡Compra Exitosa!", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese un número entero válido en la cantidad.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } else if (e.getSource() == btnAccesoAdmin) {
            // Validación directa para entrar al panel administrativo
            JTextField txtDoc = new JTextField();
            JPasswordField txtPass = new JPasswordField();
            Object[] message = {
                "Documento ID:", txtDoc,
                "Contraseña:", txtPass
            };

            int option = JOptionPane.showConfirmDialog(this, message, "Autenticación de Administrador", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                String doc = txtDoc.getText().trim();
                String pass = new String(txtPass.getPassword()).trim();

                if (doc.equals(admin.getDocumento()) && pass.equals(admin.getContrasena())) {
                    new VentanaAdmin(admin, inventario).setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Credenciales incorrectas.", "Acceso Denegado", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
}