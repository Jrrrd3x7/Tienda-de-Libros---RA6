/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.Objects;

/**
 *
 * @author Doqq777
 */
public class Libro {

    private String titulo;
    private String ISBN;
    private ArrayList<String> autores = new ArrayList<>();
    private double precio;
    private int cantidadEnInventario;

    public Libro(String titulo, String ISBN, ArrayList<String> autores, double precio, int cantidadEnInventario) {
        this.titulo = titulo;
        this.ISBN = ISBN;
        this.autores = autores;
        this.precio = precio;
        this.cantidadEnInventario = cantidadEnInventario;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public ArrayList<String> getAutores() {
        return autores;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public void setAutores(ArrayList<String> autores) {
        this.autores = autores;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidadEnInventario() {
        return cantidadEnInventario;
    }

    public void setCantidadEnInventario(int cantidadEnInventario) {
        this.cantidadEnInventario = cantidadEnInventario;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 67 * hash + Objects.hashCode(this.titulo);
        
        return hash;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Libro other = (Libro) obj;
        return Objects.equals(this.titulo, other.titulo);
    }

    public String array() {
        return null;
    }

    @Override
    public String toString() {
        return titulo + ";" + ISBN + ";" + String.join(",", autores) + ";" + precio + ";" + cantidadEnInventario;
    }

}
