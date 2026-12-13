package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class GeneradorClientes extends Thread {

	private ArrayList<Cliente> clientes;
	private Semaphore semaforo;

	public GeneradorClientes(ArrayList<Cliente> clientes, Semaphore semaforo) {
		this.clientes = clientes;
		this.semaforo = semaforo;
	}

}
