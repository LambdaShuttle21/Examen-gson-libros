package com.peter;

public class Libro {
    // 1;Cien años de soledad;Gabriel García Márquez;1967;18.50;3
    private String id;
    private String titulo;
    private String autor;
    private Integer anio;
    private Double precio;
    private Integer cantidad;
    private Double total;

    public Libro(String id, String titulo, String autor, Integer anio, Double precio, Integer cantidad) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.precio = precio;
        this.cantidad = cantidad;
        this.total = precio * cantidad;
    }

    public Libro() {
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public Integer getAnio() {
        return anio;
    }

    public Double getPrecio() {
        return precio;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return "Libro [id=" + id + ", titulo=" + titulo + ", autor=" + autor + ", anio=" + anio + ", precio=" + precio
                + ", cantidad=" + cantidad + "]";
    }

}
