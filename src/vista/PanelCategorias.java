package vista;

import modelo.Categoria;
import modelo.GestorGastos;
import util.Utilidades;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Panel para gestionar categorías.
 * Extiende JPanel e implementa la interfaz de gestión de categorías.
 */
public class PanelCategorias extends JPanel {
    private GestorGastos gestor;
    private DefaultListModel<Categoria> modeloLista;
    private JList<Categoria> listaCategorias;
    private JTextField txtNombre;
    private JTextArea txtDescripcion;
    private JButton btnColorChooser;
    private Color colorSeleccionado;
    private Categoria categoriaSeleccionada;

    /**
     * Constructor del panel de categorías
     */
    public PanelCategorias() {
        this.gestor = GestorGastos.getInstancia();
        this.colorSeleccionado = Color.BLUE;
        inicializarComponentes();
        cargarCategorias();
    }

    /**
     * Inicializa los componentes del panel
     */
    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));
        setBorder(new EmptyBorder(10, 10, 10, 10));

        // Panel izquierdo - Lista de categorías
        JPanel panelLista = crearPanelLista();
        add(panelLista, BorderLayout.CENTER);

        // Panel derecho - Formulario
        JPanel panelFormulario = crearPanelFormulario();
        add(panelFormulario, BorderLayout.EAST);
    }

    /**
     * Crea el panel de lista de categorías
     */
    private JPanel crearPanelLista() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(new TitledBorder("Categorías Registradas"));

        modeloLista = new DefaultListModel<>();
        listaCategorias = new JList<>(modeloLista);
        listaCategorias.setCellRenderer(new CategoriaRenderer());
        listaCategorias.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        listaCategorias.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) {
                    categoriaSeleccionada = listaCategorias.getSelectedValue();
                    if (categoriaSeleccionada != null) {
                        cargarCategoriaEnFormulario();
                    }
                }
            }
        });

        JScrollPane scroll = new JScrollPane(listaCategorias);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Crea el panel de formulario
     */
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new TitledBorder("Datos de Categoría"));
        panel.setPreferredSize(new Dimension(300, 0));

        // Nombre
        panel.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(20);
        panel.add(txtNombre);
        panel.add(Box.createVerticalStrut(10));

        // Descripción
        panel.add(new JLabel("Descripción:"));
        txtDescripcion = new JTextArea(3, 20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        JScrollPane scrollDesc = new JScrollPane(txtDescripcion);
        panel.add(scrollDesc);
        panel.add(Box.createVerticalStrut(10));

        // Color
        panel.add(new JLabel("Color:"));
        btnColorChooser = new JButton("Seleccionar Color");
        btnColorChooser.setBackground(colorSeleccionado);
        btnColorChooser.setOpaque(true);
        btnColorChooser.addActionListener(e -> seleccionarColor());
        panel.add(btnColorChooser);
        panel.add(Box.createVerticalStrut(20));

        // Botones
        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 5, 5));

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(e -> agregarCategoria());
        panelBotones.add(btnAgregar);

        JButton btnEditar = new JButton("Editar");
        btnEditar.addActionListener(e -> editarCategoria());
        panelBotones.add(btnEditar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> eliminarCategoria());
        panelBotones.add(btnEliminar);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        panelBotones.add(btnLimpiar);

        panel.add(panelBotones);

        return panel;
    }

    /**
     * Selecciona un color usando JColorChooser
     */
    private void seleccionarColor() {
        Color color = JColorChooser.showDialog(this, "Seleccionar Color", colorSeleccionado);
        if (color != null) {
            colorSeleccionado = color;
            btnColorChooser.setBackground(colorSeleccionado);
        }
    }

    /**
     * Agrega una nueva categoría
     */
    private void agregarCategoria() {
        if (!validarFormulario()) {
            return;
        }

        Categoria categoria = new Categoria(0, txtNombre.getText().trim(),
                txtDescripcion.getText().trim(),
                colorSeleccionado);
        gestor.agregarCategoria(categoria);
        cargarCategorias();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this, "Categoría agregada exitosamente",
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Edita la categoría seleccionada
     */
    private void editarCategoria() {
        if (categoriaSeleccionada == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una categoría para editar",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!validarFormulario()) {
            return;
        }

        boolean exito = gestor.editarCategoria(categoriaSeleccionada.getId(),
                txtNombre.getText().trim(),
                txtDescripcion.getText().trim(),
                colorSeleccionado);

        if (exito) {
            cargarCategorias();
            limpiarFormulario();
            JOptionPane.showMessageDialog(this, "Categoría editada exitosamente",
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Elimina la categoría seleccionada
     */
    private void eliminarCategoria() {
        if (categoriaSeleccionada == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una categoría para eliminar",
                    "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar la categoría '" + categoriaSeleccionada.getNombre() + "'?",
                "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);

        if (confirmacion == JOptionPane.YES_OPTION) {
            boolean exito = gestor.eliminarCategoria(categoriaSeleccionada.getId());

            if (exito) {
                cargarCategorias();
                limpiarFormulario();
                JOptionPane.showMessageDialog(this, "Categoría eliminada exitosamente",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se puede eliminar la categoría porque tiene gastos asociados",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Valida el formulario
     */
    private boolean validarFormulario() {
        if (!Utilidades.validarTextoNoVacio(txtNombre.getText())) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio",
                    "Error de Validación", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    /**
     * Carga las categorías en la lista
     */
    private void cargarCategorias() {
        modeloLista.clear();
        for (Categoria categoria : gestor.obtenerTodasLasCategorias()) {
            modeloLista.addElement(categoria);
        }
    }

    /**
     * Carga la categoría seleccionada en el formulario
     */
    private void cargarCategoriaEnFormulario() {
        txtNombre.setText(categoriaSeleccionada.getNombre());
        txtDescripcion.setText(categoriaSeleccionada.getDescripcion());
        colorSeleccionado = categoriaSeleccionada.getColor();
        btnColorChooser.setBackground(colorSeleccionado);
    }

    /**
     * Limpia el formulario
     */
    private void limpiarFormulario() {
        txtNombre.setText("");
        txtDescripcion.setText("");
        colorSeleccionado = Color.BLUE;
        btnColorChooser.setBackground(colorSeleccionado);
        categoriaSeleccionada = null;
        listaCategorias.clearSelection();
    }

    /**
     * Renderer personalizado para mostrar categorías con colores
     */
    private class CategoriaRenderer extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                int index, boolean isSelected,
                boolean cellHasFocus) {
            JLabel label = (JLabel) super.getListCellRendererComponent(list, value,
                    index, isSelected,
                    cellHasFocus);

            if (value instanceof Categoria) {
                Categoria cat = (Categoria) value;
                label.setText(cat.getNombre());
                label.setIcon(crearIconoColor(cat.getColor()));
            }

            return label;
        }

        private Icon crearIconoColor(Color color) {
            return new Icon() {
                @Override
                public void paintIcon(Component c, Graphics g, int x, int y) {
                    g.setColor(color);
                    g.fillRect(x, y, getIconWidth(), getIconHeight());
                    g.setColor(Color.BLACK);
                    g.drawRect(x, y, getIconWidth(), getIconHeight());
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
    }
}
