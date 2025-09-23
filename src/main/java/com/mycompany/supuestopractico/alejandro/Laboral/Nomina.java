package com.mycompany.supuestopractico.alejandro.Laboral;

public class Nomina {

    private static final int SUELDO_BASE[] = {
        50000, 70000, 90000, 110000, 130000,
        150000, 170000, 190000, 210000, 230000
    };

    public int sueldo(Empleado e) {
        int sueldoBase = SUELDO_BASE[e.getCategoria() - 1];
        int sueldoFinal = sueldoBase + (5000 * e.getAnyos());
        return sueldoFinal;
    }
}
