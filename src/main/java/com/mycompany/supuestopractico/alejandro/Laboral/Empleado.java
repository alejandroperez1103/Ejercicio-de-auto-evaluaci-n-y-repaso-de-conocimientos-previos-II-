package com.mycompany.supuestopractico.alejandro.Laboral;

public class Empleado extends Persona {

    private int categoria, anyos;

    public Empleado(int categoria, int anyos, String nombre, String dni, char sexo) {
        super(nombre, dni, sexo);
        assert categoria > 0 && categoria < 11 && anyos > 0;
        this.categoria = categoria;
        this.anyos = anyos;
    }

    public Empleado(String nombre, String dni, char sexo) {
        super(nombre, dni, sexo);
        this.categoria = 1;
        this.anyos = 0;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    public int getCategoria() {
        return categoria;
    }

    public void incrAnyo() {
        this.anyos++;
    }

    public void imprime() {
        System.out.println("El nombre del empleado es " + this.nombre + ", el dni es " + this.dni + ", su sexo es " + this.sexo + " de la categoria "
                + this.categoria + " y tiene " + this.anyos + " anios trabajados");
    }

    public int getAnyos() {
        return anyos;
    }
}
