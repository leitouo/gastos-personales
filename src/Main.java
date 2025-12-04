import modelo.GestorGastos;
import persistencia.PersistenciaDatos;
import vista.VentanaPrincipal;

import javax.swing.*;

/**
 * Clase principal que inicia la aplicación.
 * Punto de entrada del sistema de control de gastos.
 */
public class Main {
    /**
     * Método principal
     */
    public static void main(String[] args) {
        // Configurar Look and Feel del sistema
        configurarLookAndFeel();

        // Iniciar la aplicación en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            try {
                // Cargar datos persistentes
                GestorGastos gestor = GestorGastos.getInstancia();
                PersistenciaDatos.cargarDatos(gestor);

                // Crear y mostrar la ventana principal
                VentanaPrincipal ventana = new VentanaPrincipal();
                ventana.setVisible(true);

                System.out.println("Sistema de Control de Gastos iniciado correctamente");
            } catch (Exception e) {
                mostrarErrorInicio(e);
            }
        });
    }

    /**
     * Configura el Look and Feel de la aplicación
     */
    private static void configurarLookAndFeel() {
        try {
            // Intentar usar el Look and Feel del sistema
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

            // Configuraciones adicionales de UI
            UIManager.put("Button.font", new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));
            UIManager.put("Label.font", new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));
            UIManager.put("TextField.font", new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));
            UIManager.put("Table.font", new java.awt.Font("Arial", java.awt.Font.PLAIN, 12));

        } catch (Exception e) {
            System.err.println("No se pudo establecer el Look and Feel: " + e.getMessage());
            // Continuar con el Look and Feel por defecto
        }
    }

    /**
     * Muestra un mensaje de error si falla el inicio
     */
    private static void mostrarErrorInicio(Exception e) {
        String mensaje = "Error al iniciar la aplicación:\n" + e.getMessage();
        JOptionPane.showMessageDialog(null,
                mensaje,
                "Error de Inicio",
                JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
        System.exit(1);
    }
}
