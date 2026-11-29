package SistemaVentas;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
    
public class Proyecto { 
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            Inventario inventario = new Inventario();
            VentanaTienda tienda = new VentanaTienda(inventario);
            tienda.setVisible(true);
        });
    }
}