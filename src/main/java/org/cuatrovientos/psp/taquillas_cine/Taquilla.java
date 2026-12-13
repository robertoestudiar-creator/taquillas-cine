package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class Taquilla extends Thread{
	
	private static final Random rnd= new Random();
	private ArrayList<Cliente> clientes;
	private Semaphore semaforo;
	private ArrayList<Cola> colas;
	private Cine cine;
	
	public Taquilla(ArrayList<Cliente> clientes,Semaphore semaforo,Cine cine) {
		this.clientes= clientes;
		this.semaforo=semaforo;
		this.cine=cine;
		
	}
	
	@Override
	public void run() {
		try {
			while (true) {
				Cliente cliente = sacarCliente();
				esperar();
				meterEnCine(cliente);
			}
		} catch (InterruptedException e) {
		}
	}

	private void meterEnCine(Cliente cliente) {
		if (cliente != null) {
			cine.añadirCliente(cliente);
		}
	}

	private int calcularTiempoEsperaVenta() {
		return rnd.nextInt(Config.TIEMPO_CUESTA_VENDER_ENTRADA_MINIMO,Config.TIEMPO_CUESTA_VENDER_ENTRADA_MAXIMO+1);
	}

	private void esperar() throws InterruptedException {
		sleep(calcularTiempoEsperaVenta());
	}

	private Cliente sacarCliente() throws InterruptedException {
		semaforo.acquire();
		try {
			if(clientes.isEmpty()) return null;
			Cliente cliente = clientes.get(0);
			clientes.remove(0);
			return cliente;
		} finally {
			semaforo.release();
		}
	}

	private Cola elegirCola() {
		Cola elegida = colas.get(0);
		for (Cola cola : colas) {
			if (cola.getNumeroClientes() > elegida.getNumeroClientes()) {
				elegida = cola;
			}
		}
		return elegida;
	}
}
