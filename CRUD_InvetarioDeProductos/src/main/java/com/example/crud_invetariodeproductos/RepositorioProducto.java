package com.example.crud_invetariodeproductos;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class RepositorioProducto {
    //el archivo se creara en la carpeta
    private final String RUTA_ARCHIVO = "inventario.csv";

    public List<Producto> cargar() {
        List<Producto> lista = new ArrayList<>();
        File archivo = new File(RUTA_ARCHIVO);

        if (!archivo.exists()) return lista;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 5) {
                    lista.add(new Producto(
                            datos[0], datos[1],
                            Double.parseDouble(datos[2]),
                            Integer.parseInt(datos[3]), datos[4]
                    ));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error al querer cargar datos: " + e.getMessage());
        }
        return lista;
    }

    public void guardar(List<Producto> productos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_ARCHIVO))) {
            for (Producto p : productos) {
                bw.write(p.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error para guardar datos: " + e.getMessage());
        }
    }
}