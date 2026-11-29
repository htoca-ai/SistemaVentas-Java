package SistemaVentas;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class VentanaLogin extends JDialog {
    private JTextField txtUsuario;
    private JPasswordField txtClave;
    private Administrador adminDefecto;

    public VentanaLogin(VentanaTienda padre, Inventario inventario) {
        super(padre, "Acceso Administrativo - ALKOTECH", true);
        this.adminDefecto = new Administrador("ADM-01", "Administrador Principal", "admin@alkotech.com", "admin", "1234");

        setSize(360, 220);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout(10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(2, 2, 10, 10));
        panelCampos.setBorder(new EmptyBorder(20, 20, 10, 20));
        txtUsuario = new JTextField();
        txtClave = new JPasswordField();

        panelCampos.add(new JLabel("Usuario:")); panelCampos.add(txtUsuario);
        panelCampos.add(new JLabel("Contraseña:")); panelCampos.add(txtClave);
        add(panelCampos, BorderLayout.CENTER);

        JButton btnIngresar = new JButton("Ingresar al Panel");
        btnIngresar.setBackground(new Color(17, 17, 17));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnIngresar.setOpaque(true);
        btnIngresar.setBorderPainted(false);
        btnIngresar.setFocusPainted(false);
        btnIngresar.setPreferredSize(new Dimension(170, 35));
        btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnIngresar.addActionListener(e -> {
            String user = txtUsuario.getText().trim();
            String pass = new String(txtClave.getPassword());
            if (adminDefecto.autenticar(user, pass)) {
                dispose();
                new VentanaAdmin(padre, inventario).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Credenciales incorrectas (Prueba: admin / 1234)");
            }
        });

        JPanel panelSur = new JPanel();
        panelSur.setBorder(new EmptyBorder(0, 0, 12, 0));
        panelSur.add(btnIngresar);
        add(panelSur, BorderLayout.SOUTH);
    }
}