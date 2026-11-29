package SistemaVentas;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class VentanaHistorial extends JDialog {
    public VentanaHistorial(JDialog padre, Inventario inventario) {
        super(padre, "Historial y Auditoría de Ventas", true);
        setSize(750, 420);
        setLocationRelativeTo(padre);
        setLayout(new BorderLayout(10, 10));

        JTextArea areaHistorial = new JTextArea();
        areaHistorial.setEditable(false);
        areaHistorial.setFont(new Font("Consolas", Font.PLAIN, 13));
        areaHistorial.setBorder(new EmptyBorder(10, 10, 10, 10));

        List<String> registros = inventario.leerHistorialVentas();
        if (registros.isEmpty()) {
            areaHistorial.setText("Aún no se han registrado ventas en historial_ventas.txt");
        } else {
            StringBuilder sb = new StringBuilder();
            for (String r : registros) {
                sb.append(r).append("\n------------------------------------------------------------\n");
            }
            areaHistorial.setText(sb.toString());
        }

        add(new JScrollPane(areaHistorial), BorderLayout.CENTER);
    }
}