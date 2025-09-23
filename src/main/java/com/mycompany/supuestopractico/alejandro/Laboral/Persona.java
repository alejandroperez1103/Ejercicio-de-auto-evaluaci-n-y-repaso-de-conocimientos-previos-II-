package com.mycompany.supuestopractico.alejandro.Laboral;

public class Persona {

    public String nombre, dni;
    public char sexo;

    public Persona(String nombre, String dni, char sexo) {
        this.nombre = nombre;
        this.dni = dni;
        this.sexo = sexo;
    }

    public Persona(String nombre, char sexo) {
        this.nombre = nombre;
        this.sexo = sexo;
    }

    public void setDni(String nuevoDni) {
        nuevoDni = dni;
    }

    public void Imprime() {
        System.out.println("Me llamo " + nombre + " y mi DNI es" + dni);
    }
}
