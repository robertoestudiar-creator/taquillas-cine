package org.cuatrovientos.psp.taquillas_cine;

public class Cliente {
	
    private final int numero;
    private boolean atendido = false;

    public Cliente(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public boolean isAtendido() {
        return atendido;
    }

    public void atender() {
        atendido = true;
    }
}
