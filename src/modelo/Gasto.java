package modelo;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Clase que representa un gasto individual.
 * Implementa Serializable para permitir la persistencia de datos.
 * Implementa Comparable para ordenamiento por fecha.
 */
public class Gasto implements Serializable, Comparable<Gasto> {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private LocalDate fecha;
    private double monto;
    private Categoria categoria;
    private String descripcion;
    
    /**
     * Constructor completo de Gasto
     */
    public Gasto(int id, LocalDate fecha, double monto, Categoria categoria, String descripcion) {
        this.id = id;
        this.fecha = fecha;
        this.monto = monto;
        this.categoria = categoria;
        this.descripcion = descripcion;
    }
    
    /**
     * Constructor sin descripción
     */
    public Gasto(int id, LocalDate fecha, double monto, Categoria categoria) {
        this(id, fecha, monto, categoria, "");
    }
    
    // Getters y Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public LocalDate getFecha() {
        return fecha;
    }
    
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    
    public double getMonto() {
        return monto;
    }
    
    public void setMonto(double monto) {
        this.monto = monto;
    }
    
    public Categoria getCategoria() {
        return categoria;
    }
    
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    @Override
    public int compareTo(Gasto otro) {
        // Ordenar por fecha descendente (más reciente primero)
        return otro.fecha.compareTo(this.fecha);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Gasto gasto = (Gasto) o;
        return id == gasto.id;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return String.format("%s - $%.2f - %s", fecha, monto, categoria.getNombre());
    }
}
