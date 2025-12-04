package persistencia;

import modelo.Gasto;
import modelo.Categoria;
import modelo.GestorGastos;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase responsable de la persistencia de datos.
 * Guarda y carga gastos y categorías desde archivos.
 */
public class PersistenciaDatos {
    private static final String ARCHIVO_GASTOS = "datos/gastos.dat";
    private static final String ARCHIVO_CATEGORIAS = "datos/categorias.dat";
    private static final String ARCHIVO_CONFIG = "datos/config.dat";

    /**
     * Guarda todos los datos del sistema
     */
    public static void guardarDatos(GestorGastos gestor) {
        crearDirectorioDatos();
        guardarGastos(gestor.obtenerTodosLosGastos());
        guardarCategorias(gestor.obtenerTodasLasCategorias());
        guardarConfiguracion(gestor.getSiguienteIdGasto(), gestor.getSiguienteIdCategoria());
    }

    /**
     * Carga todos los datos del sistema
     */
    public static void cargarDatos(GestorGastos gestor) {
        List<Gasto> gastos = cargarGastos();
        List<Categoria> categorias = cargarCategorias();
        int[] config = cargarConfiguracion();

        if (!categorias.isEmpty() || !gastos.isEmpty()) {
            gestor.cargarDatos(gastos, categorias, config[0], config[1]);
        }
    }

    /**
     * Crea el directorio de datos si no existe
     */
    private static void crearDirectorioDatos() {
        File directorio = new File("datos");
        if (!directorio.exists()) {
            directorio.mkdir();
        }
    }

    /**
     * Guarda la lista de gastos
     */
    private static void guardarGastos(List<Gasto> gastos) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(ARCHIVO_GASTOS))) {
            oos.writeObject(gastos);
        } catch (IOException e) {
            System.err.println("Error al guardar gastos: " + e.getMessage());
        }
    }

    /**
     * Carga la lista de gastos
     */
    @SuppressWarnings("unchecked")
    private static List<Gasto> cargarGastos() {
        File archivo = new File(ARCHIVO_GASTOS);
        if (!archivo.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(ARCHIVO_GASTOS))) {
            return (List<Gasto>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar gastos: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Guarda la lista de categorías
     */
    private static void guardarCategorias(List<Categoria> categorias) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(ARCHIVO_CATEGORIAS))) {
            oos.writeObject(categorias);
        } catch (IOException e) {
            System.err.println("Error al guardar categorías: " + e.getMessage());
        }
    }

    /**
     * Carga la lista de categorías
     */
    @SuppressWarnings("unchecked")
    private static List<Categoria> cargarCategorias() {
        File archivo = new File(ARCHIVO_CATEGORIAS);
        if (!archivo.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(ARCHIVO_CATEGORIAS))) {
            return (List<Categoria>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar categorías: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Guarda la configuración (IDs)
     */
    private static void guardarConfiguracion(int siguienteIdGasto, int siguienteIdCategoria) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(ARCHIVO_CONFIG))) {
            oos.writeInt(siguienteIdGasto);
            oos.writeInt(siguienteIdCategoria);
        } catch (IOException e) {
            System.err.println("Error al guardar configuración: " + e.getMessage());
        }
    }

    /**
     * Carga la configuración (IDs)
     * 
     * @return Array con [siguienteIdGasto, siguienteIdCategoria]
     */
    private static int[] cargarConfiguracion() {
        File archivo = new File(ARCHIVO_CONFIG);
        if (!archivo.exists()) {
            return new int[] { 1, 1 };
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(ARCHIVO_CONFIG))) {
            int idGasto = ois.readInt();
            int idCategoria = ois.readInt();
            return new int[] { idGasto, idCategoria };
        } catch (IOException e) {
            System.err.println("Error al cargar configuración: " + e.getMessage());
            return new int[] { 1, 1 };
        }
    }
}
