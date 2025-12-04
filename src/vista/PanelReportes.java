package vista;

import modelo.Categoria;
import modelo.Gasto;
import modelo.GestorGastos;
import util.GraficoBarras;
import util.Utilidades;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * Panel para visualizar reportes y estadísticas.
 * Extiende JPanel e implementa la interfaz de reportes.
 */
public class PanelReportes extends JPanel {
    private GestorGastos gestor;
    private GraficoBarras graficoBarras;
    private DefaultTableModel modeloTabla;
    private JTable tablaResumen;
    private JComboBox<String> cmbPeriodo;
    private JLabel lblTotalPeriodo;
    private JLabel lblPromedioGasto;
    private JLabel lblNumeroGastos;

    /**
     * Constructor del panel de reportes
     */
    public PanelReportes() {
        this.gestor = GestorGastos.getInstancia();
        inicializarComponentes();
        generarReporte();
    }

    /**
     * Inicializa los componentes del panel
     */
    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(10, 10, 10, 10));

        // Panel superior - Selector de período
        JPanel panelSuperior = crearPanelSelector();
        add(panelSuperior, BorderLayout.NORTH);

        // Panel central - Gráfico y tabla
        JPanel panelCentral = crearPanelCentral();
        add(panelCentral, BorderLayout.CENTER);

        // Panel inferior - Estadísticas
        JPanel panelInferior = crearPanelEstadisticas();
        add(panelInferior, BorderLayout.SOUTH);
    }

    /**
     * Crea el panel selector de período
     */
    private JPanel crearPanelSelector() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(new TitledBorder("Período de Reporte"));

        panel.add(new JLabel("Seleccionar Período:"));

        cmbPeriodo = new JComboBox<>(new String[] {
                "Mes Actual",
                "Últimos 3 Meses",
                "Últimos 6 Meses",
                "Año Actual",
                "Todos"
        });

        cmbPeriodo.addActionListener(e -> generarReporte());
        panel.add(cmbPeriodo);

        JButton btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> generarReporte());
        panel.add(btnActualizar);

        return panel;
    }

    /**
     * Crea el panel central con gráfico y tabla
     */
    private JPanel crearPanelCentral() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 0));

        // Panel izquierdo - Gráfico
        JPanel panelGrafico = new JPanel(new BorderLayout());
        panelGrafico.setBorder(new TitledBorder("Gastos por Categoría"));

        graficoBarras = new GraficoBarras("Distribución de Gastos");
        panelGrafico.add(graficoBarras, BorderLayout.CENTER);

        panel.add(panelGrafico);

        // Panel derecho - Tabla resumen
        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBorder(new TitledBorder("Resumen por Categoría"));

        String[] columnas = { "Categoría", "Total", "Porcentaje" };
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaResumen = new JTable(modeloTabla);
        tablaResumen.getColumnModel().getColumn(0).setPreferredWidth(150);
        tablaResumen.getColumnModel().getColumn(1).setPreferredWidth(100);
        tablaResumen.getColumnModel().getColumn(2).setPreferredWidth(80);

        JScrollPane scroll = new JScrollPane(tablaResumen);
        panelTabla.add(scroll, BorderLayout.CENTER);

        panel.add(panelTabla);

        return panel;
    }

    /**
     * Crea el panel de estadísticas
     */
    private JPanel crearPanelEstadisticas() {
        JPanel panel = new JPanel(new GridLayout(1, 3, 20, 0));
        panel.setBorder(new TitledBorder("Estadísticas del Período"));

        // Total del período
        JPanel panelTotal = new JPanel(new BorderLayout());
        panelTotal.add(new JLabel("Total Gastado:", SwingConstants.CENTER),
                BorderLayout.NORTH);
        lblTotalPeriodo = new JLabel("$0.00", SwingConstants.CENTER);
        lblTotalPeriodo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTotalPeriodo.setForeground(new Color(220, 53, 69));
        panelTotal.add(lblTotalPeriodo, BorderLayout.CENTER);
        panel.add(panelTotal);

        // Promedio por gasto
        JPanel panelPromedio = new JPanel(new BorderLayout());
        panelPromedio.add(new JLabel("Promedio por Gasto:", SwingConstants.CENTER),
                BorderLayout.NORTH);
        lblPromedioGasto = new JLabel("$0.00", SwingConstants.CENTER);
        lblPromedioGasto.setFont(new Font("Arial", Font.BOLD, 20));
        lblPromedioGasto.setForeground(new Color(0, 123, 255));
        panelPromedio.add(lblPromedioGasto, BorderLayout.CENTER);
        panel.add(panelPromedio);

        // Número de gastos
        JPanel panelNumero = new JPanel(new BorderLayout());
        panelNumero.add(new JLabel("Número de Gastos:", SwingConstants.CENTER),
                BorderLayout.NORTH);
        lblNumeroGastos = new JLabel("0", SwingConstants.CENTER);
        lblNumeroGastos.setFont(new Font("Arial", Font.BOLD, 20));
        lblNumeroGastos.setForeground(new Color(40, 167, 69));
        panelNumero.add(lblNumeroGastos, BorderLayout.CENTER);
        panel.add(panelNumero);

        return panel;
    }

    /**
     * Genera el reporte según el período seleccionado
     */
    private void generarReporte() {
        String periodoSeleccionado = (String) cmbPeriodo.getSelectedItem();
        LocalDate fechaInicio;
        LocalDate fechaFin = LocalDate.now();

        switch (periodoSeleccionado) {
            case "Mes Actual":
                fechaInicio = Utilidades.primerDiaMesActual();
                fechaFin = Utilidades.ultimoDiaMesActual();
                break;
            case "Últimos 3 Meses":
                fechaInicio = Utilidades.fechaHaceMeses(3);
                break;
            case "Últimos 6 Meses":
                fechaInicio = Utilidades.fechaHaceMeses(6);
                break;
            case "Año Actual":
                fechaInicio = Utilidades.primerDiaAnioActual();
                fechaFin = Utilidades.ultimoDiaAnioActual();
                break;
            default: // "Todos"
                List<Gasto> todosGastos = gestor.obtenerTodosLosGastos();
                if (todosGastos.isEmpty()) {
                    limpiarReporte();
                    return;
                }
                fechaInicio = todosGastos.stream()
                        .map(Gasto::getFecha)
                        .min(LocalDate::compareTo)
                        .orElse(LocalDate.now());
                fechaFin = todosGastos.stream()
                        .map(Gasto::getFecha)
                        .max(LocalDate::compareTo)
                        .orElse(LocalDate.now());
                break;
        }

        generarReportePorPeriodo(fechaInicio, fechaFin);
    }

    /**
     * Genera el reporte para un período específico
     */
    private void generarReportePorPeriodo(LocalDate fechaInicio, LocalDate fechaFin) {
        List<Gasto> gastosPeriodo = gestor.filtrarPorFechas(fechaInicio, fechaFin);

        if (gastosPeriodo.isEmpty()) {
            limpiarReporte();
            return;
        }

        // Calcular totales por categoría
        Map<Categoria, Double> totalesPorCategoria = gestor.calcularTotalPorCategoria(fechaInicio, fechaFin);

        // Actualizar gráfico
        graficoBarras.setDatos(totalesPorCategoria);

        // Actualizar tabla
        actualizarTablaResumen(totalesPorCategoria);

        // Actualizar estadísticas
        actualizarEstadisticas(gastosPeriodo);
    }

    /**
     * Actualiza la tabla resumen
     */
    private void actualizarTablaResumen(Map<Categoria, Double> totalesPorCategoria) {
        modeloTabla.setRowCount(0);

        double totalGeneral = totalesPorCategoria.values().stream()
                .mapToDouble(Double::doubleValue)
                .sum();

        for (Map.Entry<Categoria, Double> entry : totalesPorCategoria.entrySet()) {
            Categoria categoria = entry.getKey();
            Double total = entry.getValue();
            double porcentaje = (total / totalGeneral) * 100;

            Object[] fila = {
                    categoria.getNombre(),
                    Utilidades.formatearMoneda(total),
                    String.format("%.1f%%", porcentaje)
            };
            modeloTabla.addRow(fila);
        }
    }

    /**
     * Actualiza las estadísticas
     */
    private void actualizarEstadisticas(List<Gasto> gastos) {
        double total = gestor.calcularTotal(gastos);
        double promedio = gestor.calcularPromedio(gastos);
        int numero = gastos.size();

        lblTotalPeriodo.setText(Utilidades.formatearMoneda(total));
        lblPromedioGasto.setText(Utilidades.formatearMoneda(promedio));
        lblNumeroGastos.setText(String.valueOf(numero));
    }

    /**
     * Limpia el reporte cuando no hay datos
     */
    private void limpiarReporte() {
        modeloTabla.setRowCount(0);
        lblTotalPeriodo.setText("$0.00");
        lblPromedioGasto.setText("$0.00");
        lblNumeroGastos.setText("0");
        graficoBarras.setDatos(Map.of());
    }

    /**
     * Actualiza el panel (útil para refrescar desde otros paneles)
     */
    public void actualizar() {
        generarReporte();
    }
}
