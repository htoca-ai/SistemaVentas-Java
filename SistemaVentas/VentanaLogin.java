package SistemaVentas;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class VentanaLogin extends JFrame implements ActionListener {

    private JPanel panel;
    private JTextField campoUsuario;
    private JPasswordField campoClave;
    private JButton btnIngresar;

    private Inventario inventario;
    private Administrador admin;
    private Cliente cliente;

    public VentanaLogin(Inventario inventario, Administrador admin, Cliente cliente) {
        this.inventario = inventario;
        this.admin = admin;
        this.cliente = cliente;

        setTitle("Acceso al Sistema - Ventas e Inventario");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        iniciarComponentes();
    }

    private void iniciarComponentes() {
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 240, 245));
        getContentPane().add(panel);

        JLabel lblTitulo = new JLabel("INICIAR SESIÓN");
        lblTitulo.setBounds(100, 20, 200, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(40, 40, 90));
        panel.add(lblTitulo);

        JLabel lblUsuario = new JLabel("Documento / ID:");
        lblUsuario.setBounds(50, 80, 150, 25);
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(lblUsuario);

        campoUsuario = new JTextField();
        campoUsuario.setBounds(50, 110, 280, 30);
        panel.add(campoUsuario);

        JLabel lblClave = new JLabel("Contraseña:");
        lblClave.setBounds(50, 150, 150, 25);
        lblClave.setFont(new Font("Arial", Font.PLAIN, 14));
        panel.add(lblClave);

        campoClave = new JPasswordField();
        campoClave.setBounds(50, 180, 280, 30);
        panel.add(campoClave);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(120, 230, 140, 40);
        btnIngresar.setFont(new Font("Arial", Font.BOLD, 14));
        btnIngresar.setBackground(new Color(70, 130, 180));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.addActionListener(this);
        panel.add(btnIngresar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnIngresar) {
            String doc = campoUsuario.getText().trim();
            String pass = new String(campoClave.getPassword()).trim();

            if (doc.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (admin.getDocumento().equals(doc) && admin.validarClave(pass)) {
                JOptionPane.showMessageDialog(this, "¡Bienvenido Administrador: " + admin.getNombre() + "!");
                new VentanaAdmin(admin, inventario).setVisible(true);
                dispose();
            } else if (cliente.getDocumento().equals(doc) && cliente.validarClave(pass)) {
                JOptionPane.showMessageDialog(this, "¡Bienvenido Cliente: " + cliente.getNombre() + "!");
                new VentanaCliente(cliente, inventario, admin).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Credenciales incorrectas.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}