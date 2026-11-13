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
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class VentanaCliente extends JFrame implements ActionListener {

    private JPanel panel;
    private JList<String> listaProductosUI;
    private DefaultListModel<String> modeloLista;
    private JScrollPane scrollLista;
    private JTextField campoCantidad;
    private JButton btnComprar, btnCerrarSesion;

    private Inventario inventario;
    private Cliente cliente;
    private Administrador admin;

    public VentanaCliente(Cliente cliente, Inventario inventario, Administrador admin) {
        this.cliente = cliente;
        this.inventario = inventario;
        this.admin = admin;

        setTitle("Tienda en Línea - Catálogo de Clientes");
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

        JLabel lblBienvenida = new JLabel("¡Bienvenido, " + cliente.getNombre() + "!");
        lblBienvenida.setBounds(30, 20, 400, 30);
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 18));
        lblBienvenida.setForeground(new Color(40, 70, 120));
        panel.add(lblBienvenida);

        JLabel lblSubtitulo = new JLabel("Catálogo de Productos Disponibles:");
        lblSubtitulo.setBounds(30, 60, 300, 20);
        lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(lblSubtitulo);

        modeloLista = new DefaultListModel<>();
        listaProductosUI = new JList<>(modeloLista);

        scrollLista = new JScrollPane(listaProductosUI);
        scrollLista.setBounds(30, 90, 575, 200);
        panel.add(scrollLista);

        JLabel lblCantidad = new JLabel("Cantidad a comprar:");
        lblCantidad.setBounds(30, 315, 140, 25);
        lblCantidad.setFont(new Font("Arial", Font.PLAIN, 13));
        panel.add(lblCantidad);

        campoCantidad = new JTextField("1");
        campoCantidad.setBounds(170, 315, 60, 25);
        panel.add(campoCantidad);

        btnComprar = new JButton("Realizar Compra");
        btnComprar.setBounds(250, 315, 160, 25);
        btnComprar.setBackground(new Color(40, 167, 69));
        btnComprar.setForeground(Color.WHITE);
        btnComprar.setFont(new Font("Arial", Font.BOLD, 12));
        btnComprar.addActionListener(this);
        panel.add(btnComprar);

        btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.setBounds(240, 380, 150, 35);
        btnCerrarSesion.setBackground(new Color(178, 34, 34));
        btnCerrarSesion.setForeground(Color.WHITE);
        btnCerrarSesion.setFont(new Font("Arial", Font.BOLD, 13));
        btnCerrarSesion.addActionListener(this);
        panel.add(btnCerrarSesion);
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
        listaProductosUI.revalidate();
        listaProductosUI.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnComprar) {
            int indice = listaProductosUI.getSelectedIndex();
            
            if (indice < 0) {
                JOptionPane.showMessageDialog(this, "Por favor, haga clic sobre un producto de la lista para seleccionarlo.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int cantidad = Integer.parseInt(campoCantidad.getText().trim());
                Producto prod = inventario.getProductos().get(indice);

                if (cantidad <= 0) {
                    JOptionPane.showMessageDialog(this, "Ingrese una cantidad mayor a cero.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                if (cantidad > prod.getStock()) {
                    JOptionPane.showMessageDialog(this, "Stock insuficiente. Disponibles: " + prod.getStock(), "Error de Stock", JOptionPane.ERROR_MESSAGE);
                } else {
                    double total = prod.getPrecio() * cantidad;
                    
                    prod.setStock(prod.getStock() - cantidad);
                    
                    Venta venta = new Venta(cliente.getNombre(), prod.getReferencia(), prod.getNombre(), cantidad, total);
                    inventario.registrarVenta(venta);
                    
                    SwingUtilities.invokeLater(() -> {
                        cargarProductos();
                        if (indice < modeloLista.getSize()) {
                            listaProductosUI.setSelectedIndex(indice);
                        }
                    });

                    String resumen = "--- FACTURA DE COMPRA ---\n" +
                                     "Fecha/Hora: " + venta.getFechaHora() + "\n" +
                                     "Cliente: " + cliente.getNombre() + "\n" +
                                     "Referencia: " + prod.getReferencia() + "\n" +
                                     "Producto: " + prod.getNombre() + "\n" +
                                     "Cantidad: " + cantidad + "\n" +
                                     "Total a Pagar: $" + String.format("%,.0f", total) + " COP";
                    
                    JOptionPane.showMessageDialog(this, resumen, "Compra Exitosa", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese una cantidad entera válida.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == btnCerrarSesion) {
            new VentanaLogin(inventario, admin, cliente).setVisible(true);
            dispose();
        }
    }
}