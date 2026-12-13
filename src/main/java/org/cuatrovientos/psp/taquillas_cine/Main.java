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

}
