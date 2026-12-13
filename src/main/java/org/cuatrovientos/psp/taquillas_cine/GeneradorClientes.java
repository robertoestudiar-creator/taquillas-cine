package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class GeneradorClientes extends Thread {

	private static final Random rnd = new Random();
	private ArrayList<Cliente> clientes;
	private Semaphore semaforo;
	private int numeroProximoCliente = 1;

	public GeneradorClientes(ArrayList<Cliente> clientes, Semaphore semaforo) {
		this.clientes = clientes;
		this.semaforo = semaforo;
	}

	@Override
	public void run() {
		try {
			while (!isInterrupted()) {
				esperar();
				encolarCliente();
			}
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	private int calcularTiempoEsperaLlegada() {
		return Config.TIEMPO_MINUTO / rnd.nextInt(Config.CLIENTES_POR_MINUTO_MINIMO, Config.CLIENTES_POR_MINUTO_MAXIMO + 1);
	}

	private void esperar() {
		try {
			sleep(calcularTiempoEsperaLlegada());
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	private void encolarCliente() throws InterruptedException {
		semaforo.acquire();
		try {
			clientes.add(new Cliente(numeroProximoCliente++));
		} finally {
			semaforo.release();
		}
	}

}
