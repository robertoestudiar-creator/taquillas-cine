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
	
	public String getNombre() {
		return nombre;
	}
	
	public String getPelicula() {
		return pelicula;
	}
	
	private boolean hayAsientos() {
		return clientesDentro.size()<cantidadAsientos;
	}
	
	public synchronized boolean añadirCliente(Cliente c) {
		if(!hayAsientos()) {
			return false;
		}
		clientesDentro.add(c);
		avisarSiEstaLleno();
		return true;
	}

	private void avisarSiEstaLleno() {
		if(!hayAsientos()) {
			notify();
		}
	}
	
	public synchronized void esperarFin() {
		try {
			if(hayAsientos()) { //Esto es solo por si se ponen muy pocos asientos y tiempos de espera muy pequeños, como norma general no deberia saltar				
				wait(Config.DURACION_VENTA);
			}
		} catch (InterruptedException e) {
		}
	}
	
	public synchronized int getNumeroClientes() {
		return clientesDentro.size();
	}


}
