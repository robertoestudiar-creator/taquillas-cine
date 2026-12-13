package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class GeneradorClientes extends Thread {

	private static final Random rnd = new Random();
	private ArrayList<Cliente> clientes;
	private Semaphore semaforo;

	public GeneradorClientes(ArrayList<Cliente> clientes, Semaphore semaforo) {
		this.clientes = clientes;
		this.semaforo = semaforo;
	}

	private int calcularTiempoEsperaLlegada() {
		return Config.TIEMPO_MINUTO / rnd.nextInt(Config.CLIENTES_POR_MINUTO_MINIMO, Config.CLIENTES_POR_MINUTO_MAXIMO + 1);
	}

}
