package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	private static ArrayList<Taquilla> crearTaquillas(ArrayList<Cliente> clientes, Semaphore semaforo, Cine cine) {
		ArrayList<Taquilla> taquillas = new ArrayList<>();
		for (int i = 0; i < Config.NUMERO_TAQUILLAS; i++) {
			taquillas.add(new Taquilla(clientes, semaforo, cine));
		}
		return taquillas;
	}

	private static void empezarVenta(ArrayList<Taquilla> taquillas, GeneradorClientes generador) {
		generador.start();
		for (Taquilla taquilla : taquillas) {
			taquilla.start();
		}
	}

	private static void terminarVenta(ArrayList<Taquilla> taquillas, GeneradorClientes generador) throws InterruptedException {
		generador.interrupt();
		for (Taquilla taquilla : taquillas) {
			taquilla.interrupt();
		}
		generador.join();
		for (Taquilla taquilla : taquillas) {
			taquilla.join();
		}
	}

}
