package com.peter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class GestionLibro {

    // LEER LIBROS
    public static void main(String[] args) {

        List<Libro> libros = new ArrayList<>();
        double importeTotal = 0;

        try (
                BufferedReader br = new BufferedReader(new FileReader("libros.txt"));
                BufferedWriter bw = new BufferedWriter(new FileWriter("errores.log"))) {

            String linea;
            int indiceLibrosTxt = 0;
            double importeLibrosTxt = 0;
            br.readLine();// para saltarme la cabecera q no tiene libro

            while ((linea = br.readLine()) != null) {
                indiceLibrosTxt = indiceLibrosTxt + 1;

                // 1;Shatterpoint;Matthew Stover;2003;18.50;3

                String[] partes = linea.split(";"); // separo la linea por el caracter ; y lo guardo en un array de
                                                    // string, cada parte del libro se guarda en una posicion del array
                if (Double.parseDouble(partes[4]) > 0 && Integer.parseInt(partes[5]) > 0
                        && Integer.parseInt(partes[3]) > 0) {// precio mayor 0, cantidad mayor 0 y anio mayor a 0

                    Libro libro = new Libro(partes[0], partes[1], partes[2], Integer.parseInt(partes[3]),
                            Double.parseDouble(partes[4]), Integer.parseInt(partes[5]));// convierto a objeto

                    libros.add(libro);// Ahrego a libros
                    importeLibrosTxt = importeLibrosTxt + libro.getTotal();// .getTotal() me devuelve el total del
                                                                           // libro, que es precio * cantidad, lo sumo
                                                                           // al importe total
                    System.out.println("\nExito! " + partes[1] + " correctamente agregado a la lista");
                } else {
                    registrarError(
                            "\nError en linea: " + indiceLibrosTxt + " revisar precio, cantidad y anio del libro", bw);
                }
            }
            System.out.println("\nImporte total valido: " + importeLibrosTxt);
            System.out.println("Libros procesados correctamente: " + libros.size());
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e.getMessage());
        }

        // CONVIRTIENDO A JSON
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("libros.json"))) {

            Gson gson = new GsonBuilder().setPrettyPrinting().create(); // creo un objeto Gson con formato bonito, el
                                                                        // metodo setPrettyPrinting hace que el json se
                                                                        // vea mas legible
            String json = gson.toJson(libros); // convierto a json, el metodo toJson recibe un objeto y lo convierte a
                                               // json, en este caso la lista de libros
            bw.write(json); // escribo el json en el archivo
            System.out.println("\nArchivo libros.json creado con exito!");
        } catch (Exception e) {
            // TODO: handle exception
        }

        // REGISTRANDO ERRORES EN .LOG
    }

    public static void registrarError(String mensaje, BufferedWriter log) throws IOException {
        System.out.println(mensaje);
        log.write(mensaje);
        log.newLine();
    }
}
