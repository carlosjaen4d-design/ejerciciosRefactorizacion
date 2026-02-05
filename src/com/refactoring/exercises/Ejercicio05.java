package com.refactoring.exercises;

//EJERCICIO 5: Extract Local Variable (Extraer Variable Local)
//Extrae las subexpresiones complejas a variables locales

public class Ejercicio05 {

    public double calcularPrecioFinal(double precioBase, double tasaImpuesto, double descuento) {
        double FaactorImpuesto = 1 + tasaImpuesto;
		return precioBase * FaactorImpuesto * (1 - descuento);
    }
}
//Seleccionamos "1 + tasaImpuesto"-> Refactor->Extract local variable
