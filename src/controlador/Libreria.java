/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package controlador;

import persistencia.Archivo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import modelo.Libro;

/**
 *
 * @author Doqq777
 */
public class Libreria {

    private static HashMap<String, Libro> inventarioLibros = new HashMap<String, Libro>();

    public Libreria() {

        inventarioLibros = Archivo.cargar();
    }

    public static void guardar() {
        try {
            Archivo.guardar(inventarioLibros);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void agregarLibro(Libro libro) throws Exception {
        if (inventarioLibros.containsKey(libro.getISBN())) {
            throw new Exception("El libro ya existe.");
        }
        inventarioLibros.put(libro.getISBN(), libro);
    }

    public void actualizarLibro(String ISBN, String titulo, double Precio, int Cantidad) throws Exception {
        Libro actualizar = inventarioLibros.get(ISBN);
        if (actualizar == null) {
            throw new Exception("El libro no existe");
        }
        actualizar.setTitulo(titulo);
        actualizar.setPrecio(Precio);
        actualizar.setCantidadEnInventario(Cantidad);
    }

    public void eliminarLibro(String ISBN) throws Exception {
        if (inventarioLibros.containsKey(ISBN)) {
            inventarioLibros.remove(ISBN);
        } else {
            throw new Exception("El libro no existe");
        }

    }

    public Libro buscarLibro(String ISBN) {
        return inventarioLibros.get(ISBN);
    }

}
