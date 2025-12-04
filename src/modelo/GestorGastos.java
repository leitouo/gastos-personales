package modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Clase principal de lógica de negocio para gestionar gastos y categorías.
 * Implementa el patrón Singleton para garantizar una única instancia.
 */
public class GestorGastos {
    private static GestorGastos instancia;

    private List<Gasto> gastos;
    private List<Categoria> categorias;
    private int siguienteIdGasto;
    private int siguienteIdCategoria;

    /**
     * Constructor privado para implementar Singleton
     */
    private GestorGastos() {
        this.gastos = new ArrayList<>();
        this.categorias = new ArrayList<>();
        this.siguienteIdGasto = 1;
        this.siguienteIdCategoria = 1;
        inicializarCategoriasDefault();
    }

    /**
     * Obtiene la instancia única del GestorGastos
     */
    public static GestorGastos getInstancia() {
        if (instancia == null) {
            instancia = new GestorGastos();
        }
        return instancia;
    }

    /**
     * Inicializa categorías predeterminadas
     */
    private void inicializarCategoriasDefault() {
        agregarCategoria(new Categoria(siguienteIdCategoria++, "Alimentación",
                "Comida y bebidas", new java.awt.Color(76, 175, 80)));
        agregarCategoria(new Categoria(siguienteIdCategoria++, "Transporte",
                "Gasolina, transporte público", new java.awt.Color(33, 150, 243)));
        agregarCategoria(new Categoria(siguienteIdCategoria++, "Entretenimiento",
                "Cine, juegos, salidas", new java.awt.Color(156, 39, 176)));
        agregarCategoria(new Categoria(siguienteIdCategoria++, "Servicios",
                "Luz, agua, internet", new java.awt.Color(255, 152, 0)));
        agregarCategoria(new Categoria(siguienteIdCategoria++, "Salud",
                "Medicamentos, consultas", new java.awt.Color(244, 67, 54)));
        agregarCategoria(new Categoria(siguienteIdCategoria++, "Educación",
                "Libros, cursos", new java.awt.Color(0, 188, 212)));
        agregarCategoria(new Categoria(siguienteIdCategoria++, "Otros",
                "Gastos varios", new java.awt.Color(158, 158, 158)));
    }

    // ==================== GESTIÓN DE GASTOS ====================

    /**
     * Agrega un nuevo gasto
     */
    public void agregarGasto(Gasto gasto) {
        gasto.setId(siguienteIdGasto++);
        gastos.add(gasto);
        Collections.sort(gastos);
    }

    /**
     * Edita un gasto existente
     */
    public boolean editarGasto(int id, LocalDate fecha, double monto,
            Categoria categoria, String descripcion) {
        Gasto gasto = buscarGastoPorId(id);
        if (gasto != null) {
            gasto.setFecha(fecha);
            gasto.setMonto(monto);
            gasto.setCategoria(categoria);
            gasto.setDescripcion(descripcion);
            Collections.sort(gastos);
            return true;
        }
        return false;
    }

    /**
     * Elimina un gasto
     */
    public boolean eliminarGasto(int id) {
        return gastos.removeIf(g -> g.getId() == id);
    }

    /**
     * Busca un gasto por ID
     */
    public Gasto buscarGastoPorId(int id) {
        return gastos.stream()
                .filter(g -> g.getId() == id)
                .findFirst()
                .orElse(null);
    }

    /**
     * Obtiene todos los gastos
     */
    public List<Gasto> obtenerTodosLosGastos() {
        return new ArrayList<>(gastos);
    }

    /**
     * Filtra gastos por categoría
     */
    public List<Gasto> filtrarPorCategoria(Categoria categoria) {
        return gastos.stream()
                .filter(g -> g.getCategoria().equals(categoria))
                .collect(Collectors.toList());
    }

    /**
     * Filtra gastos por rango de fechas
     */
    public List<Gasto> filtrarPorFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        return gastos.stream()
                .filter(g -> !g.getFecha().isBefore(fechaInicio) &&
                        !g.getFecha().isAfter(fechaFin))
                .collect(Collectors.toList());
    }

    /**
     * Filtra gastos por categoría y rango de fechas
     */
    public List<Gasto> filtrarPorCategoriaYFechas(Categoria categoria,
            LocalDate fechaInicio,
            LocalDate fechaFin) {
        return gastos.stream()
                .filter(g -> g.getCategoria().equals(categoria))
                .filter(g -> !g.getFecha().isBefore(fechaInicio) &&
                        !g.getFecha().isAfter(fechaFin))
                .collect(Collectors.toList());
    }

    // ==================== GESTIÓN DE CATEGORÍAS ====================

    /**
     * Agrega una nueva categoría
     */
    public void agregarCategoria(Categoria categoria) {
        if (categoria.getId() == 0) {
            categoria.setId(siguienteIdCategoria++);
        }
        categorias.add(categoria);
    }

    /**
     * Edita una categoría existente
     */
    public boolean editarCategoria(int id, String nombre, String descripcion,
            java.awt.Color color) {
        Categoria categoria = buscarCategoriaPorId(id);
        if (categoria != null) {
            categoria.setNombre(nombre);
            categoria.setDescripcion(descripcion);
            categoria.setColor(color);
            return true;
        }
        return false;
    }

    /**
     * Elimina una categoría (solo si no tiene gastos asociados)
     */
    public boolean eliminarCategoria(int id) {
        Categoria categoria = buscarCategoriaPorId(id);
        if (categoria != null) {
            // Verificar si hay gastos con esta categoría
            boolean tieneGastos = gastos.stream()
                    .anyMatch(g -> g.getCategoria().equals(categoria));

            if (!tieneGastos) {
                return categorias.removeIf(c -> c.getId() == id);
            }
        }
        return false;
    }

    /**
     * Busca una categoría por ID
     */
    public Categoria buscarCategoriaPorId(int id) {
        return categorias.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }

    /**
     * Obtiene todas las categorías
     */
    public List<Categoria> obtenerTodasLasCategorias() {
        return new ArrayList<>(categorias);
    }

    // ==================== CÁLCULOS Y ESTADÍSTICAS ====================

    /**
     * Calcula el total de una lista de gastos
     */
    public double calcularTotal(List<Gasto> listaGastos) {
        return listaGastos.stream()
                .mapToDouble(Gasto::getMonto)
                .sum();
    }

    /**
     * Calcula el total por categoría en un período
     */
    public Map<Categoria, Double> calcularTotalPorCategoria(LocalDate fechaInicio,
            LocalDate fechaFin) {
        Map<Categoria, Double> totales = new HashMap<>();

        List<Gasto> gastosPeriodo = filtrarPorFechas(fechaInicio, fechaFin);

        for (Gasto gasto : gastosPeriodo) {
            Categoria cat = gasto.getCategoria();
            totales.put(cat, totales.getOrDefault(cat, 0.0) + gasto.getMonto());
        }

        return totales;
    }

    /**
     * Calcula el promedio de gastos
     */
    public double calcularPromedio(List<Gasto> listaGastos) {
        if (listaGastos.isEmpty())
            return 0.0;
        return calcularTotal(listaGastos) / listaGastos.size();
    }

    /**
     * Obtiene el gasto más alto
     */
    public Gasto obtenerGastoMasAlto(List<Gasto> listaGastos) {
        return listaGastos.stream()
                .max((g1, g2) -> Double.compare(g1.getMonto(), g2.getMonto()))
                .orElse(null);
    }

    // ==================== PERSISTENCIA ====================

    /**
     * Establece los datos cargados desde archivo
     */
    public void cargarDatos(List<Gasto> gastosGuardados,
            List<Categoria> categoriasGuardadas,
            int ultimoIdGasto, int ultimoIdCategoria) {
        this.gastos = gastosGuardados;
        this.categorias = categoriasGuardadas;
        this.siguienteIdGasto = ultimoIdGasto;
        this.siguienteIdCategoria = ultimoIdCategoria;
    }

    /**
     * Obtiene el siguiente ID de gasto
     */
    public int getSiguienteIdGasto() {
        return siguienteIdGasto;
    }

    /**
     * Obtiene el siguiente ID de categoría
     */
    public int getSiguienteIdCategoria() {
        return siguienteIdCategoria;
    }
}
