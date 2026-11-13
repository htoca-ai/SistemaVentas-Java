package SistemaVentas;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class VentanaHistorial extends JFrame {

    public VentanaHistorial(Inventario inventario) {
        setTitle("Historial de Ventas y Transacciones");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitulo = new JLabel("REGISTRO DE VENTAS REALIZADAS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(30, 50, 100));
        add(lblTitulo, BorderLayout.NORTH);

        String[] columnas = {"Cliente", "Referencia", "Producto", "Cantidad", "Total (COP)"};
        DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hace la tabla de solo lectura
            }
        };

        for (Venta v : inventario.getHistorialVentas()) {
            Object[] fila = {
                v.getCliente(),
                v.getReferencia(),
                v.getProducto(),
                v.getCantidad(),
                "$ " + String.format("%,.0f", v.getTotal())
            };
            modeloTabla.addRow(fila);
        }

        JTable tablaVentas = new JTable(modeloTabla);
        tablaVentas.setRowHeight(22);
        JScrollPane scrollTabla = new JScrollPane(tablaVentas);
        add(scrollTabla, BorderLayout.CENTER);

        JPanel panelBoton = new JPanel();
        JButton btnCerrar = new JButton("Cerrar Ventana");
        btnCerrar.setBackground(new Color(128, 0, 0));
        btnCerrar.setForeground(Color.WHITE);
        btnCerrar.addActionListener(e -> dispose());
        panelBoton.add(btnCerrar);
        add(panelBoton, BorderLayout.SOUTH);
    }
}