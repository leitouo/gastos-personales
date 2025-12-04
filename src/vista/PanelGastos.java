package vista;

import modelo.Categoria;
import modelo.Gasto;
import modelo.GestorGastos;
import util.Utilidades;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Panel para gestionar gastos.
 * Extiende JPanel e implementa la interfaz de gestión de gastos.
 */
public class PanelGastos extends JPanel {
    private GestorGastos gestor;
    private DefaultTableModel modeloTabla;
    private JTable tablaGastos;
    private JSpinner spinnerFecha;
    private JTextField txtMonto;
    private JComboBox<Categoria> cmbCategoria;
    private JTextArea txtDescripcion;
    private JLabel lblTotal;
    private JSpinner spinnerFiltroInicio;
    private JSpinner spinnerFiltroFin;
    private JComboBox<Categoria> cmbFiltroCategoria;
    private Gasto gastoSeleccionado;

    /**
     * Constructor del panel de gastos
     */
    public PanelGastos() {
        this.gestor = GestorGastos.getInstancia();
        inicializarComponentes();
        cargarGastos();
    }

    /**
     * Inicializa los componentes del panel
     */
    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(10, 10, 10, 10));

        // Panel superior - Formulario
        JPanel panelSuperior = crearPanelFormulario();
        add(panelSuperior, BorderLayout.NORTH);

        // Panel central - Tabla
        JPanel panelCentral = crearPanelTabla();
        add(panelCentral, BorderLayout.CENTER);

        // Panel inferior - Filtros y total
        JPanel panelInferior = crearPanelInferior();
        add(panelInferior, BorderLayout.SOUTH);
    }

    /**
     * Crea el panel de formulario
     */
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel();
        panel.setBorder(new TitledBorder("Registrar Gasto"));
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fecha
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Fecha:"), gbc);

        gbc.gridx = 1;
        spinnerFecha = crearSelectorFecha();
        panel.add(spinnerFecha, gbc);

        // Monto
        gbc.gridx = 2;
        panel.add(new JLabel("Monto:"), gbc);

        gbc.gridx = 3;
        txtMonto = new JTextField(10);
        panel.add(txtMonto, gbc);

        // Categoría
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Categoría:"), gbc);

        gbc.gridx = 1;
        cmbCategoria = new JComboBox<>();
        cargarCategorias();
        panel.add(cmbCategoria, gbc);

        // Descripción
        gbc.gridx = 2;
        panel.add(new JLabel("Descripción:"), gbc);

        gbc.gridx = 3;
        txtDescripcion = new JTextArea(2, 10);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        JScrollPane scrollDesc = new JScrollPane(txtDescripcion);
        panel.add(scrollDesc, gbc);

        // Botones
        gbc.gridx = 4;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 5, 5));

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(e -> agregarGasto());
        panelBotones.add(btnAgregar);

        JButton btnEditar = new JButton("Editar");
        btnEditar.addActionListener(e -> editarGasto());
        panelBotones.add(btnEditar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminarGasto());
        panelBotones.add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        panelBotones.add(btnLimpiar);

        panel.add(panelBotones, gbc);

        return panel;
    }

    /**
     * Crea el panel de tabla
     */
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new TitledBorder("Gastos Registrados"));

        String[] columnas = { "ID", "Fecha", "Monto", "Categoría", "Descripción" };
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaGastos = new JTable(modeloTabla);
        tablaGastos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaGastos.getColumnModel().getColumn(0).setPreferredWidth(50);
        tablaGastos.getColumnModel().getColumn(1).setPreferredWidth(100);
        tablaGastos.getColumnModel().getColumn(2).setPreferredWidth(100);
        tablaGastos.getColumnModel().getColumn(3).setPreferredWidth(120);
        tablaGastos.getColumnModel().getColumn(4).setPreferredWidth(250);

        tablaGastos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int filaSeleccionada = tablaGastos.getSelectedRow();
                if (filaSeleccionada >= 0) {
                    int id = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
                    gastoSeleccionado = gestor.buscarGastoPorId(id);
                    cargarGastoEnFormulario();
                }
            }
        });

        JScrollPane scroll = new JScrollPane(tablaGastos);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Crea el panel inferior con filtros y total
     */
    private JPanel crearPanelInferior() {
        JPanel panel = new JPanel(new BorderLayout());

        // Panel de filtros
        JPanel panelFiltros = new JPanel();
        panelFiltros.setBorder(new TitledBorder("Filtros"));

        panelFiltros.add(new JLabel("Desde:"));
        spinnerFiltroInicio = crearSelectorFecha();
        panelFiltros.add(spinnerFiltroInicio);

        panelFiltros.add(new JLabel("Hasta:"));
        spinnerFiltroFin = crearSelectorFecha();
        panelFiltros.add(spinnerFiltroFin);

        panelFiltros.add(new JLabel("Categoría:"));
        cmbFiltroCategoria = new JComboBox<>();
        cmbFiltroCategoria.addItem(null); // Opción "Todas"
        panelFiltros.add(cmbFiltroCategoria);

        JButton btnFiltrar = new JButton("Filtrar");
        btnFiltrar.addActionListener(e -> aplicarFiltros());
        panelFiltros.add(btnFiltrar);

        JButton btnLimpiarFiltros = new JButton("Limpiar Filtros");
        btnLimpiarFiltros.addActionListener(e -> limpiarFiltros());
        panelFiltros.add(btnLimpiarFiltros);

        panel.add(panelFiltros, BorderLayout.CENTER);

        // Panel de total
        JPanel panelTotal = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelTotal.add(new JLabel("Total:"));
        lblTotal = new JLabel("$0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setForeground(new Color(0, 128, 0));
        panelTotal.add(lblTotal);

        panel.add(panelTotal, BorderLayout.SOUTH);

        return panel;
    }

    /**
     * Crea un selector de fecha usando JSpinner
     */
    private JSpinner crearSelectorFecha() {
        SpinnerDateModel model = new SpinnerDateModel();
        JSpinner spinner = new JSpinner(model);
        JSpinner.DateEditor editor = new JSpinner.DateEditor(spinner, "dd/MM/yyyy");
        spinner.setEditor(editor);
        spinner.setPreferredSize(new Dimension(120, 25));
        return spinner;
    }

    /**
     * Carga las categorías en los combobox
     */
    private void cargarCategorias() {
        cmbCategoria.removeAllItems();
        if (cmbFiltroCategoria != null) {
            cmbFiltroCategoria.removeAllItems();
            cmbFiltroCategoria.addItem(null);
        }

        for (Categoria categoria : gestor.obtenerTodasLasCategorias()) {
            cmbCategoria.addItem(categoria);
            if (cmbFiltroCategoria != null) {
                cmbFiltroCategoria.addItem(categoria);
            }
        }
    }

    /**
     * Agrega un nuevo gasto
     */
    private void agregarGasto() {
        if (!validarFormulario()) {
            return;
        }

        LocalDate fecha = obtenerFechaDeSpinner(spinnerFecha);
        double monto = Utilidades.textoADouble(txtMonto.getText());
        Categoria categoria = (Categoria) cmbCategoria.getSelectedItem();
        String descripcion = txtDescripcion.getText().trim();

        Gasto gasto = new Gasto(0, fecha, monto, categoria, descripcion);
        gestor.agregarGasto(gasto);

        cargarGastos();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this, "Gasto agregado exitosamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Edita el gasto seleccionado
     */
    private void editarGasto() {
        if (gastoSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un gasto para editar",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!validarFormulario()) {
            return;
        }

        LocalDate fecha = obtenerFechaDeSpinner(spinnerFecha);
        double monto = Utilidades.textoADouble(txtMonto.getText());
        Categoria categoria = (Categoria) cmbCategoria.getSelectedItem();
        String descripcion = txtDescripcion.getText().trim();

        boolean exito = gestor.editarGasto(gastoSeleccionado.getId(), fecha, monto,
                categoria, descripcion);

        if (exito) {
            cargarGastos();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this, "Gasto editado exitosamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Elimina el gasto seleccionado
     */
    private void eliminarGasto() {
        if (gastoSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un gasto para eliminar",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar este gasto?",
                "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            boolean exito = gestor.eliminarGasto(gastoSeleccionado.getId());

            if (exito) {
                cargarGastos();
                limpiarFormulario();
                JOptionPane.showMessageDialog(this, "Gasto eliminado exitosamente",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }

    /**
     * Valida el formulario
     */
    private boolean validarFormulario() {
        if (!Utilidades.validarNumero(txtMonto.getText())) {
            JOptionPane.showMessageDialog(this, "Ingrese un monto válido",
                    "Error de Validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        double monto = Utilidades.textoADouble(txtMonto.getText());
        if (!Utilidades.validarMonto(monto)) {
            JOptionPane.showMessageDialog(this, "El monto debe ser mayor a cero",
                    "Error de Validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (cmbCategoria.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una categoría",
                    "Error de Validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    /**
     * Carga los gastos en la tabla
     */
    private void cargarGastos() {
        cargarGastos(gestor.obtenerTodosLosGastos());
    }

    /**
     * Carga una lista específica de gastos en la tabla
     */
    private void cargarGastos(List<Gasto> gastos) {
        modeloTabla.setRowCount(0);

        for (Gasto gasto : gastos) {
            Object[] fila = {
                    gasto.getId(),
                    Utilidades.formatearFecha(gasto.getFecha()),
                    Utilidades.formatearMoneda(gasto.getMonto()),
                    gasto.getCategoria().getNombre(),
                    gasto.getDescripcion()
            };
            modeloTabla.addRow(fila);
        }

        actualizarTotal(gastos);
        cargarCategorias();
    }

    /**
     * Actualiza el total mostrado
     */
    private void actualizarTotal(List<Gasto> gastos) {
        double total = gestor.calcularTotal(gastos);
        lblTotal.setText(Utilidades.formatearMoneda(total));
    }

    /**
     * Aplica los filtros seleccionados
     */
    private void aplicarFiltros() {
        LocalDate fechaInicio = obtenerFechaDeSpinner(spinnerFiltroInicio);
        LocalDate fechaFin = obtenerFechaDeSpinner(spinnerFiltroFin);
        Categoria categoria = (Categoria) cmbFiltroCategoria.getSelectedItem();

        List<Gasto> gastosFiltrados;

        if (categoria != null) {
            // Filtrar por fecha y categoría
            gastosFiltrados = gestor.filtrarPorCategoriaYFechas(categoria, fechaInicio, fechaFin);
        } else {
            // Filtrar solo por fecha
            gastosFiltrados = gestor.filtrarPorFechas(fechaInicio, fechaFin);
        }

        cargarGastos(gastosFiltrados);
    }

    /**
     * Limpia los filtros
     */
    private void limpiarFiltros() {
        spinnerFiltroInicio.setValue(new java.util.Date());
        spinnerFiltroFin.setValue(new java.util.Date());
        cmbFiltroCategoria.setSelectedIndex(0);
        cargarGastos();
    }

    /**
     * Carga el gasto seleccionado en el formulario
     */
    private void cargarGastoEnFormulario() {
        if (gastoSeleccionado != null) {
            establecerFechaEnSpinner(spinnerFecha, gastoSeleccionado.getFecha());
            txtMonto.setText(String.valueOf(gastoSeleccionado.getMonto()));
            cmbCategoria.setSelectedItem(gastoSeleccionado.getCategoria());
            txtDescripcion.setText(gastoSeleccionado.getDescripcion());
        }
    }

    /**
     * Limpia el formulario
     */
    private void limpiarFormulario() {
        spinnerFecha.setValue(new java.util.Date());
        txtMonto.setText("");
        if (cmbCategoria.getItemCount() > 0) {
            cmbCategoria.setSelectedIndex(0);
        }
        txtDescripcion.setText("");
        gastoSeleccionado = null;
        tablaGastos.clearSelection();
    }

    /**
     * Obtiene LocalDate de un JSpinner
     */
    private LocalDate obtenerFechaDeSpinner(JSpinner spinner) {
        java.util.Date date = (java.util.Date) spinner.getValue();
        return date.toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDate();
    }

    /**
     * Establece una fecha en un JSpinner
     */
    private void establecerFechaEnSpinner(JSpinner spinner, LocalDate fecha) {
        java.util.Date date = java.util.Date.from(
                fecha.atStartOfDay(java.time.ZoneId.systemDefault()).toInstant());
        spinner.setValue(date);
    }

    /**
     * Actualiza el panel (útil para refrescar desde otros paneles)
     */
    public void actualizar() {
        cargarGastos();
    }
}
