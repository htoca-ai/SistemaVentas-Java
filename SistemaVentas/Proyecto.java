package SistemaVentas;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Proyecto {
    public static void main(String[] args) {
        try {
            // Usa el tema multiplataforma de Java para que Windows respete los colores de fondo de los JButton
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            Inventario inventario = new Inventario();
            VentanaTienda tienda = new VentanaTienda(inventario);
            tienda.setVisible(true);
        });
    }
}