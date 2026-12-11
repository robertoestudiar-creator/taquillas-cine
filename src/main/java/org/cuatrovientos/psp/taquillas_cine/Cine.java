package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;

public class Cine {
	
	private String nombre;
	private String pelicula;
	private int cantidadAsientos;
	private ArrayList<Cliente> clientesDentro;
	
	public Cine(String nombre,String pelicula,ArrayList<Cliente> clientesDentro,int cantidadAsientos) {
		this.nombre=nombre;
		this.pelicula=pelicula;
		this.clientesDentro=clientesDentro;
		this.cantidadAsientos=cantidadAsientos;
	}
	
	private boolean hayAsientos() {
		return clientesDentro.size()<cantidadAsientos;
	}
	
	public synchronized boolean añadirCliente(Cliente c) {
		if(!hayAsientos()) {
			return false;
		}
		clientesDentro.add(c);
		if(!hayAsientos()) {
			notify();
		}
		return true;
	}
	
	public synchronized void esperarFin() {
		try {
			wait(Config.DURACION_VENTA);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}


}
