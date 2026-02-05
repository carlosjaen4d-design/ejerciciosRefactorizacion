package com.refactoring.exercises.ejercicio09;

public class Cliente {

    private boolean vip;
    
    public boolean esVIP() {
        return vip;
    }

	public double calcularDescuento(Pedido pedido) {
	    if (esVIP()) {
	        return pedido.monto * 0.15;
	    }
	    return pedido.monto * 0.05;
	}
}
