package vista;

import modelo.GestorGastos;
import persistencia.PersistenciaDatos;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Ventana principal de la aplicación.
 * Extiende JFrame e integra todos los paneles del sistema.
 */
public class VentanaPrincipal extends JFrame {
    private GestorGastos gestor;
    private JTabbedPane tabbedPane;
    private PanelGastos panelGastos;
    private PanelCategorias panelCategorias;
    private PanelReportes panelReportes;

    /**
     * Constructor de la ventana principal
     */
    public VentanaPrincipal() {
        this.gestor = GestorGastos.getInstancia();
        inicializarVentana();
        crearMenuBar();
        crearContenido();
        configurarEventos();
    }

    /**
     * Inicializa la configuración de la ventana
     */
    private void inicializarVentana() {
        setTitle("Sistema de Control de Gastos Personales");
        setSize(1200, 700);
        setMinimumSize(new Dimension(1000, 600));
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);

        // Establecer icono (opcional)
        try {
            setIconImage(new ImageIcon(getClass().getResource("/icono.png")).getImage());
        } catch (Exception e) {
            // Si no hay icono, continuar sin él
        }
    }

    /**
     * Crea la barra de menú
     */
    private void crearMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // Menú Archivo
        JMenu menuArchivo = new JMenu("Archivo");

        JMenuItem itemGuardar = new JMenuItem("Guardar Datos");
        itemGuardar.setAccelerator(KeyStroke.getKeyStroke("control S"));
        itemGuardar.addActionListener(e -> guardarDatos());
        menuArchivo.add(itemGuardar);

        menuArchivo.addSeparator();

        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.setAccelerator(KeyStroke.getKeyStroke("alt F4"));
        itemSalir.addActionListener(e -> salir());
        menuArchivo.add(itemSalir);

        menuBar.add(menuArchivo);

        // Menú Ver
        JMenu menuVer = new JMenu("Ver");

        JMenuItem itemActualizar = new JMenuItem("Actualizar Todo");
        itemActualizar.setAccelerator(KeyStroke.getKeyStroke("F5"));
        itemActualizar.addActionListener(e -> actualizarTodo());
        menuVer.add(itemActualizar);

        menuBar.add(menuVer);

        // Menú Ayuda
        JMenu menuAyuda = new JMenu("Ayuda");

        JMenuItem itemAcercaDe = new JMenuItem("Acerca de");
        itemAcercaDe.addActionListener(e -> mostrarAcercaDe());
        menuAyuda.add(itemAcercaDe);

        JMenuItem itemInstrucciones = new JMenuItem("Instrucciones de Uso");
        itemInstrucciones.addActionListener(e -> mostrarInstrucciones());
        menuAyuda.add(itemInstrucciones);

        menuBar.add(menuAyuda);

        setJMenuBar(menuBar);
    }

    /**
     * Crea el contenido principal con pestañas
     */
    private void crearContenido() {
        tabbedPane = new JTabbedPane();

        // Crear paneles
        panelGastos = new PanelGastos();
        panelCategorias = new PanelCategorias();
        panelReportes = new PanelReportes();

        // Agregar pestañas con iconos
        tabbedPane.addTab("Gastos", crearIcono("💰"), panelGastos,
                "Registrar y gestionar gastos");
        tabbedPane.addTab("Categorías", crearIcono("📁"), panelCategorias,
                "Gestionar categorías de gastos");
        tabbedPane.addTab("Reportes", crearIcono("📊"), panelReportes,
                "Ver reportes y estadísticas");

        // Listener para actualizar reportes al cambiar de pestaña
        tabbedPane.addChangeListener(e -> {
            int indice = tabbedPane.getSelectedIndex();
            if (indice == 2) { // Pestaña de reportes
                panelReportes.actualizar();
            }
        });

        add(tabbedPane, BorderLayout.CENTER);

        // Barra de estado
        JPanel barraEstado = new JPanel(new FlowLayout(FlowLayout.LEFT));
        barraEstado.setBorder(BorderFactory.createEtchedBorder());
        JLabel lblEstado = new JLabel("Sistema de Control de Gastos - Listo");
        barraEstado.add(lblEstado);
        add(barraEstado, BorderLayout.SOUTH);
    }

    /**
     * Configura los eventos de la ventana
     */
    private void configurarEventos() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                salir();
            }
        });
    }

    /**
     * Crea un icono de texto (emoji)
     */
    private Icon crearIcono(String emoji) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                g.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
                g.drawString(emoji, x, y + 14);
            }

            @Override
            public int getIconWidth() {
                return 20;
            }

            @Override
            public int getIconHeight() {
                return 20;
            }
        };
    }

    /**
     * Guarda los datos del sistema
     */
    private void guardarDatos() {
        PersistenciaDatos.guardarDatos(gestor);
        JOptionPane.showMessageDialog(this,
                "Datos guardados exitosamente",
                "Guardar",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Actualiza todos los paneles
     */
    private void actualizarTodo() {
        panelGastos.actualizar();
        panelReportes.actualizar();
        JOptionPane.showMessageDialog(this,
                "Datos actualizados",
                "Actualizar",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Muestra el diálogo "Acerca de"
     */
    private void mostrarAcercaDe() {
        String mensaje = "<html><body style='width: 300px; padding: 10px;'>" +
                "<h2>Sistema de Control de Gastos Personales</h2>" +
                "<p><b>Versión:</b> 1.0</p>" +
                "<p><b>Descripción:</b> Aplicación para gestionar gastos personales " +
                "con categorización y reportes estadísticos.</p>" +
                "<p><b>Características:</b></p>" +
                "<ul>" +
                "<li>Registro de gastos con fecha y categoría</li>" +
                "<li>Gestión de categorías personalizadas</li>" +
                "<li>Filtrado avanzado de gastos</li>" +
                "<li>Reportes gráficos y estadísticos</li>" +
                "<li>Persistencia automática de datos</li>" +
                "</ul>" +
                "<p><b>Desarrollado con:</b> Java Swing</p>" +
                "</body></html>";

        JOptionPane.showMessageDialog(this,
                mensaje,
                "Acerca de",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Muestra las instrucciones de uso
     */
    private void mostrarInstrucciones() {
        String mensaje = "<html><body style='width: 400px; padding: 10px;'>" +
                "<h2>Instrucciones de Uso</h2>" +
                "<h3>Pestaña Gastos:</h3>" +
                "<ul>" +
                "<li>Complete el formulario con fecha, monto, categoría y descripción</li>" +
                "<li>Haga clic en 'Agregar' para registrar un nuevo gasto</li>" +
                "<li>Seleccione un gasto de la tabla para editarlo o eliminarlo</li>" +
                "<li>Use los filtros para buscar gastos específicos</li>" +
                "</ul>" +
                "<h3>Pestaña Categorías:</h3>" +
                "<ul>" +
                "<li>Agregue categorías personalizadas con nombre y color</li>" +
                "<li>Seleccione una categoría de la lista para editarla</li>" +
                "<li>No puede eliminar categorías con gastos asociados</li>" +
                "</ul>" +
                "<h3>Pestaña Reportes:</h3>" +
                "<ul>" +
                "<li>Seleccione el período que desea analizar</li>" +
                "<li>Visualice gráficos de distribución de gastos</li>" +
                "<li>Consulte estadísticas detalladas del período</li>" +
                "</ul>" +
                "<p><b>Nota:</b> Los datos se guardan automáticamente al cerrar la aplicación.</p>" +
                "</body></html>";

        JOptionPane.showMessageDialog(this,
                mensaje,
                "Instrucciones de Uso",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Cierra la aplicación guardando los datos
     */
    private void salir() {
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Desea guardar los datos antes de salir?",
                "Confirmar Salida",
                JOptionPane.YES_NO_CANCEL_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            PersistenciaDatos.guardarDatos(gestor);
            System.exit(0);
        } else if (confirmacion == JOptionPane.NO_OPTION) {
            System.exit(0);
        }
        // Si es CANCEL, no hace nada
    }
}
