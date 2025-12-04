package modelo;

import java.io.Serializable;
import java.awt.Color;
import java.util.Objects;

/**
 * Clase que representa una categoría de gastos.
 * Implementa Serializable para permitir la persistencia de datos.
 */
public class Categoria implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String nombre;
    private String descripcion;
    private Color color;
    
    /**
     * Constructor completo de Categoria
     */
    public Categoria(int id, String nombre, String descripcion, Color color) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.color = color;
    }
    
    /**
     * Constructor sin descripción
     */
    public Categoria(int id, String nombre, Color color) {
        this(id, nombre, "", color);
    }
    
    // Getters y Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public Color getColor() {
        return color;
    }
    
    public void setColor(Color color) {
        this.color = color;
    }
    
    @Override
    public String toString() {
        return nombre;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Categoria categoria = (Categoria) o;
        return id == categoria.id;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
