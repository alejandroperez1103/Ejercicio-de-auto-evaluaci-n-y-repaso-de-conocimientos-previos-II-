package com.mycompany.supuestopractico.alejandro.Laboral;

import java.util.List;

public class CalculaNominas {

    Empleado e1 = new Empleado(4, 7, "James Cosling", "32000032G", 'M');
    Empleado e2 = new Empleado("Ada Lovelace", "32000031R", 'F');

    private void escribe(Empleado e, Nomina n) {
        e.imprime();
        System.out.println("Sueldo: " + n.sueldo(e));
    }

    public void ejecutarNominas() {
        Nomina n = new Nomina();
        escribe(e1, n);
        escribe(e2, n);
    }

    public static void main(String[] args) {

        CalculaNominas c = new CalculaNominas();

        c.ejecutarNominas();
        
        List<Empleado> listaEmpleados = new GestorFicherosEmp().leerFichero();
        
        System.out.println(listaEmpleados.get(0));
        
    }
}
