package com.mycompany.supuestopractico.alejandro.Laboral;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class GestorFicherosEmp {

    public List<Empleado> leerFichero() {
        String ruta = "src/mycompany/supuestopractico/alejandro/Laboral/Empleado.txt";
        String separador = ";";
        List<Empleado> listaEmpleados = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea = "";
            while ((linea = br.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }

                String[] cadena = linea.split(separador);
                String nombre = cadena[0].trim();
                String dni = cadena[1].trim();
                Character sexo = cadena[2].charAt(0);
                Integer categoria = Integer.parseInt(cadena[3]);
                Integer anyos = Integer.parseInt(cadena[4]);

                Empleado e = new Empleado(anyos, categoria, nombre, dni, sexo);

                listaEmpleados.add(e);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }

        return listaEmpleados;
    }
}
