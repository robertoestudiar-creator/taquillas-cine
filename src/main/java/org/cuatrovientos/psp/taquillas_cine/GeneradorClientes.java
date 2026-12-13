package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class GeneradorClientes extends Thread {

	private static final Random rnd = new Random();
	private ArrayList<Cliente> clientes;
	private Semaphore semaforo;
	private ArrayList<Cola> colas;
	private int numeroProximoCliente = 1;

	public GeneradorClientes(ArrayList<Cliente> clientes, Semaphore semaforo) {
		this.clientes = clientes;
		this.semaforo = semaforo;
	}

	@Override
	public void run() {
		try {
			while (true) {
				esperar();
				encolarCliente();
			}
		} catch (InterruptedException e) {
		}
	}

	public int getNumeroClientesLlegados() {
		return numeroProximoCliente - 1;
	}

	private int calcularTiempoEsperaLlegada() {
		return Config.TIEMPO_MINUTO / rnd.nextInt(Config.CLIENTES_POR_MINUTO_MINIMO, Config.CLIENTES_POR_MINUTO_MAXIMO + 1);
	}

	private void esperar() throws InterruptedException {
		sleep(calcularTiempoEsperaLlegada());
	}

	private void encolarCliente() throws InterruptedException {
		semaforo.acquire();
		try {
			clientes.add(new Cliente());
			numeroProximoCliente++;
		} finally {
			semaforo.release();
		}
	}


	private void meterEnColaMasCorta() {
		Cola cola = elegirCola();
		if (cola.hayHueco()) {
			cola.meter(new Cliente());
		}
	}

	private Cola elegirCola() {
		Cola elegida = colas.get(0);
		for (Cola cola : colas) {
			if (cola.getNumeroClientes() < elegida.getNumeroClientes()) {
				elegida = cola;
			}
		}
		return elegida;
	}
}
