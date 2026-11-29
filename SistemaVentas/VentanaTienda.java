package SistemaVentas;

import java.awt.*;
import java.io.File;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class VentanaTienda extends JFrame {
    private Inventario inventario;
    private Map<Producto, Integer> carrito;
    private JPanel panelTarjetas;
    private JTextField txtBuscar;
    private JButton btnCarrito;
    private String categoriaActual = "Todas";

    // Paleta de colores ALKOTECH / Alkomprar
    private final Color NEGRO_HEADER = new Color(17, 17, 17);
    private final Color GRIS_OSCURO = new Color(45, 45, 45);
    private final Color ROJO_MARCA = new Color(225, 0, 0);
    private final Color AMARILLO_LOGO = new Color(255, 204, 0);
    private final Color VERDE_COMPRAR = new Color(0, 150, 36);

    public VentanaTienda(Inventario inventario) {
        this.inventario = inventario;
        this.carrito = new LinkedHashMap<>();

        setTitle("ALKOTECH - Tienda de Tecnología");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        construirCabecera();
        construirPanelLateral();
        construirAreaCatalogo();
        cargarTarjetasProductos(inventario.getProductos());
    }

    private void estilizarBoton(JButton boton, Color fondo, Color texto) {
        boton.setBackground(fondo);
        boton.setForeground(texto);
        boton.setOpaque(true);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void construirCabecera() {
        JPanel contenedorNorte = new JPanel(new BorderLayout());

        // 1. Barra Negra Superior (Logo, Buscador, Admin, Carrito)
        JPanel barraNegra = new JPanel(new BorderLayout(15, 10));
        barraNegra.setBackground(NEGRO_HEADER);
        barraNegra.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel lblLogo = new JLabel("ALKOTECH");
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblLogo.setForeground(AMARILLO_LOGO);
        barraNegra.add(lblLogo, BorderLayout.WEST);

        // Buscador central
        JPanel panelBuscador = new JPanel(new BorderLayout(5, 0));
        panelBuscador.setOpaque(false);
        txtBuscar = new JTextField();
        txtBuscar.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtBuscar.setToolTipText("¿Qué producto tecnológico buscas hoy?");

        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnBuscar.setPreferredSize(new Dimension(95, 32));
        estilizarBoton(btnBuscar, ROJO_MARCA, Color.WHITE);
        btnBuscar.addActionListener(e -> aplicarFiltros());
        txtBuscar.addActionListener(e -> aplicarFiltros());

        panelBuscador.add(txtBuscar, BorderLayout.CENTER);
        panelBuscador.add(btnBuscar, BorderLayout.EAST);
        barraNegra.add(panelBuscador, BorderLayout.CENTER);

        // Botones derecha (Admin y Carrito)
        JPanel panelDerecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelDerecha.setOpaque(false);

        JButton btnAdmin = new JButton("Acceso Admin");
        btnAdmin.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnAdmin.setPreferredSize(new Dimension(130, 32));
        estilizarBoton(btnAdmin, GRIS_OSCURO, Color.WHITE);
        btnAdmin.addActionListener(e -> new VentanaLogin(this, inventario).setVisible(true));

        btnCarrito = new JButton("Mi Carrito (0)");
        btnCarrito.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnCarrito.setPreferredSize(new Dimension(135, 32));
        estilizarBoton(btnCarrito, AMARILLO_LOGO, Color.BLACK);
        btnCarrito.addActionListener(e -> abrirCheckout());

        panelDerecha.add(btnAdmin);
        panelDerecha.add(btnCarrito);
        barraNegra.add(panelDerecha, BorderLayout.EAST);

        // 2. Barra Roja de Categorías
        JPanel barraRoja = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 6));
        barraRoja.setBackground(ROJO_MARCA);
        String[] categorias = {"Todas", "Computadores", "Celulares", "Audio", "Accesorios"};
        for (String cat : categorias) {
            JButton btnCat = new JButton(cat);
            btnCat.setForeground(Color.WHITE);
            btnCat.setFont(new Font("Segoe UI", Font.BOLD, 13));
            btnCat.setContentAreaFilled(false);
            btnCat.setBorderPainted(false);
            btnCat.setFocusPainted(false);
            btnCat.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnCat.addActionListener(e -> {
                categoriaActual = cat;
                aplicarFiltros();
            });
            barraRoja.add(btnCat);
        }

        contenedorNorte.add(barraNegra, BorderLayout.NORTH);
        contenedorNorte.add(barraRoja, BorderLayout.SOUTH);
        add(contenedorNorte, BorderLayout.NORTH);
    }

    private void construirPanelLateral() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(245, 246, 248));
        sidebar.setPreferredSize(new Dimension(210, 0));
        sidebar.setBorder(new EmptyBorder(15, 15, 15, 15));

        JLabel lblFiltro = new JLabel("Filtrar por categoría:");
        lblFiltro.setFont(new Font("Segoe UI", Font.BOLD, 14));
        sidebar.add(lblFiltro);
        sidebar.add(Box.createVerticalStrut(10));

        ButtonGroup grupoCat = new ButtonGroup();
        String[] cats = {"Todas", "Computadores", "Celulares", "Audio", "Accesorios"};
        for (String c : cats) {
            JRadioButton rb = new JRadioButton(c, c.equals("Todas"));
            rb.setBackground(new Color(245, 246, 248));
            rb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            rb.setFocusPainted(false);
            rb.addActionListener(e -> {
                categoriaActual = c;
                aplicarFiltros();
            });
            grupoCat.add(rb);
            sidebar.add(rb);
            sidebar.add(Box.createVerticalStrut(5));
        }

        add(sidebar, BorderLayout.WEST);
    }

    private void construirAreaCatalogo() {
        panelTarjetas = new JPanel();
        panelTarjetas.setLayout(new BoxLayout(panelTarjetas, BoxLayout.Y_AXIS));
        panelTarjetas.setBackground(Color.WHITE);
        panelTarjetas.setBorder(new EmptyBorder(15, 15, 15, 15));

        JScrollPane scroll = new JScrollPane(panelTarjetas);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);
    }

    public void refrescarCatalogo() {
        aplicarFiltros();
    }

    private void aplicarFiltros() {
        List<Producto> filtrados = inventario.filtrar(txtBuscar.getText(), categoriaActual);
        cargarTarjetasProductos(filtrados);
    }

    private void cargarTarjetasProductos(List<Producto> lista) {
        panelTarjetas.removeAll();
        if (lista.isEmpty()) {
            JLabel lblVacio = new JLabel("No se encontraron productos con ese criterio.");
            lblVacio.setFont(new Font("Segoe UI", Font.ITALIC, 15));
            panelTarjetas.add(lblVacio);
        } else {
            for (Producto p : lista) {
                panelTarjetas.add(crearTarjetaProducto(p));
                panelTarjetas.add(Box.createVerticalStrut(12));
            }
        }
        panelTarjetas.revalidate();
        panelTarjetas.repaint();
    }

    private JPanel crearTarjetaProducto(Producto p) {
        JPanel card = new JPanel(new BorderLayout(15, 10));
        card.setBackground(Color.WHITE);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 165));
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(12, 15, 12, 15)
        ));

        // 1. Izquierda: Imagen del producto + Etiqueta Descuento
        JPanel panelImg = new JPanel(new BorderLayout());
        panelImg.setBackground(Color.WHITE);
        panelImg.setPreferredSize(new Dimension(130, 130));

        if (p.getDescuento() > 0) {
            JLabel lblDesc = new JLabel("-" + p.getDescuento() + "%", SwingConstants.CENTER);
            lblDesc.setOpaque(true);
            lblDesc.setBackground(ROJO_MARCA);
            lblDesc.setForeground(Color.WHITE);
            lblDesc.setFont(new Font("Segoe UI", Font.BOLD, 11));
            panelImg.add(lblDesc, BorderLayout.NORTH);
        }

        JLabel lblFoto = new JLabel("", SwingConstants.CENTER);
        cargarImagenEscalada(p.getRutaImagen(), lblFoto, 115, 115, p.getCategoria());
        panelImg.add(lblFoto, BorderLayout.CENTER);
        card.add(panelImg, BorderLayout.WEST);

        // 2. Centro: Título, Marca y Especificaciones Técnicas
        JPanel panelInfo = new JPanel();
        panelInfo.setLayout(new BoxLayout(panelInfo, BoxLayout.Y_AXIS));
        panelInfo.setBackground(Color.WHITE);

        JLabel lblMarca = new JLabel(p.getMarca().toUpperCase() + " • " + p.getCategoria());
        lblMarca.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblMarca.setForeground(Color.GRAY);

        JLabel lblNombre = new JLabel(p.getNombre());
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblNombre.setForeground(new Color(30, 30, 30));

        JLabel lblSpecs = new JLabel("<html>• " + p.getEspecificaciones().replace("•", "<br>•") + "</html>");
        lblSpecs.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSpecs.setForeground(new Color(80, 80, 80));

        JLabel lblStock = new JLabel(p.getStock() > 0 ? "Disponible (" + p.getStock() + " unid.)" : "Agotado");
        lblStock.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblStock.setForeground(p.getStock() > 0 ? VERDE_COMPRAR : ROJO_MARCA);

        panelInfo.add(lblMarca);
        panelInfo.add(lblNombre);
        panelInfo.add(Box.createVerticalStrut(5));
        panelInfo.add(lblSpecs);
        panelInfo.add(Box.createVerticalStrut(5));
        panelInfo.add(lblStock);
        card.add(panelInfo, BorderLayout.CENTER);

        // 3. Derecha: Precio y Botón Agregar al Carrito
        JPanel panelPrecio = new JPanel();
        panelPrecio.setLayout(new BoxLayout(panelPrecio, BoxLayout.Y_AXIS));
        panelPrecio.setBackground(Color.WHITE);
        panelPrecio.setPreferredSize(new Dimension(170, 130));

        if (p.getDescuento() > 0) {
            JLabel lblAntes = new JLabel("<html><strike>$" + String.format("%,.0f", p.getPrecio()) + "</strike></html>");
            lblAntes.setForeground(Color.GRAY);
            lblAntes.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            panelPrecio.add(lblAntes);
        }

        JLabel lblPrecioFinal = new JLabel("$" + String.format("%,.0f", p.getPrecioFinal()));
        lblPrecioFinal.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblPrecioFinal.setForeground(ROJO_MARCA);
        panelPrecio.add(lblPrecioFinal);
        panelPrecio.add(Box.createVerticalStrut(15));

        JButton btnAgregar = new JButton(p.getStock() > 0 ? "Agregar" : "Agotado");
        btnAgregar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnAgregar.setMaximumSize(new Dimension(140, 36));
        btnAgregar.setEnabled(p.getStock() > 0);
        estilizarBoton(btnAgregar, p.getStock() > 0 ? VERDE_COMPRAR : Color.LIGHT_GRAY, Color.WHITE);
        btnAgregar.addActionListener(e -> agregarAlCarrito(p));

        panelPrecio.add(btnAgregar);
        card.add(panelPrecio, BorderLayout.EAST);

        return card;
    }

    private void cargarImagenEscalada(String ruta, JLabel destino, int w, int h, String textoRespaldo) {
        try {
            ImageIcon icon = null;
            String rutaNormalizada = ruta.startsWith("/") ? ruta : "/" + ruta;

            // 1. Busca dentro del paquete de recursos (funciona en NetBeans, JAR y GitHub)
            URL url = getClass().getResource(rutaNormalizada);
            if (url != null) {
                icon = new ImageIcon(url);
            } else {
                // 2. Respaldo en disco local (funciona en VS Code / terminal desde raíz o src)
                String rutaRelativa = rutaNormalizada.substring(1); // ej. "imagenes/laptop.png"
                String[] posiblesRutas = {
                    rutaRelativa,
                    "src/" + rutaRelativa,
                    "SistemaVentas/" + rutaRelativa
                };
                for (String posible : posiblesRutas) {
                    File archivo = new File(posible);
                    if (archivo.exists()) {
                        icon = new ImageIcon(archivo.getAbsolutePath());
                        break;
                    }
                }
            }

            if (icon != null && icon.getIconWidth() > 0) {
                Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
                destino.setIcon(new ImageIcon(img));
                destino.setText("");
                return;
            }
        } catch (Exception ignored) {}

        destino.setText("[" + textoRespaldo + "]");
        destino.setBorder(new LineBorder(Color.LIGHT_GRAY));
    }

    private void agregarAlCarrito(Producto p) {
        int enCarrito = carrito.getOrDefault(p, 0);
        if (enCarrito + 1 > p.getStock()) {
            JOptionPane.showMessageDialog(this, "No hay más stock disponible de este producto.");
            return;
        }
        carrito.put(p, enCarrito + 1);
        actualizarContadorCarrito();
        JOptionPane.showMessageDialog(this, "Agregado: " + p.getNombre());
    }

    public void actualizarContadorCarrito() {
        int totalItems = carrito.values().stream().mapToInt(Integer::intValue).sum();
        btnCarrito.setText("Mi Carrito (" + totalItems + ")");
    }

    private void abrirCheckout() {
        if (carrito.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tu carrito está vacío. Agrega productos primero.");
            return;
        }
        new VentanaCliente(this, inventario, carrito).setVisible(true);
    }
}