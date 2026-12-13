package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;

public class Cola {

	private ArrayList<Cliente> clientes = new ArrayList<>();
	private int capacidad;

	public Cola(int capacidad) {
		this.capacidad = capacidad;
	}

	public boolean hayHueco() {
		return clientes.size() < capacidad;
	}

	public boolean estaVacia() {
		return clientes.isEmpty();
	}

	public int getNumeroClientes() {
		return clientes.size();
	}

	public void meter(Cliente cliente) {
		clientes.add(cliente);
	}

	public Cliente sacar() {
		Cliente cliente = clientes.get(0);
		clientes.remove(0);
		return cliente;
	}
}
