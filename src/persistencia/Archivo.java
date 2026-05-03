/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import controlador.Libreria;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import javax.swing.JOptionPane;
import modelo.Libro;

/**
 *
 * @author Doqq777
 */
public class Archivo {

    static BufferedWriter bw;
    static BufferedReader br;
    static FileReader fr;
    static String line;
    private static String rutaCarpeta = System.getProperty("user.dir") + File.separator + "datos";
    private static String rutaArchivo = rutaCarpeta + File.separator + "libros.txt";

    public static void guardar(HashMap<String, Libro> inventarioLibros) throws Exception {
        try {
            File carpeta = new File(rutaCarpeta);
            if (!carpeta.exists()) {
                carpeta.mkdir();

            }

            File archivo = new File(rutaArchivo);
            if (!archivo.exists()) {
                archivo.createNewFile();

            }
            bw = new BufferedWriter(new FileWriter(rutaArchivo, false));
            for (Libro libro : inventarioLibros.values()) {
                bw.write(libro + System.getProperty("line.separator"));
            }
            bw.close();
        } catch (IOException e) {

            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al guardar:\n" + e.getMessage());

        }
    }

    public static HashMap<String, Libro> cargar() {
        HashMap<String, Libro> cargarLibros = new HashMap<>();

        try {
            File carpeta = new File(rutaCarpeta);
            if (!carpeta.exists()) {
                carpeta.mkdir();
            }

            File archivo = new File(rutaArchivo);
            if (!archivo.exists()) {
                archivo.createNewFile();
            }

            fr = new FileReader(rutaArchivo);
            br = new BufferedReader(fr);
            while ((line = br.readLine()) != null) {
                String[] dato = line.split(";");

                ArrayList<String> autores = new ArrayList<>(Arrays.asList(dato[2].split(",")));
                Libro libro = new Libro(dato[0], dato[1], autores, Double.parseDouble(dato[3]), Integer.parseInt(dato[4]));
                cargarLibros.put(dato[1], libro);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error al cargar");
        }

        return cargarLibros;
    }

}
