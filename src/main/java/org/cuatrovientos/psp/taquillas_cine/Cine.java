package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;

public class Cine {
	
	private String nombre;
	private String pelicula;
	private int cantidadAsientos;
	private ArrayList<Cliente> clientesDentro;
	
	public Cine(String nombre,String pelicula,ArrayList<Cliente> clientesDentro) {
		this.nombre=nombre;
		this.pelicula=pelicula;
		this.clientesDentro=clientesDentro;
	}
	
	private boolean hayAsientos() {
		return cantidadAsientos==clientesDentro.size();
	}

}
