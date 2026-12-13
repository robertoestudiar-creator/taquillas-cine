package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class Main {

	private static final String TEXTO_VIERON_PELICULA = "Vieron la película: ";
	private static final String TEXTO_SIN_ENTRADA = "Sin entrada: ";
	private static final String TEXTO_TIEMPO_VENTA = "Tiempo de venta: ";
	private static final String TEXTO_MINUTOS = " min ";
	private static final String TEXTO_SEGUNDOS = " s";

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

	private static void mostrarResultados(Cine cine, GeneradorClientes generador, long tiempoVentaMs) {
		int vieronPelicula = cine.getNumeroClientes();
		int sinEntrada = generador.getNumeroClientesLlegados() - vieronPelicula;
		long segundosVenta = tiempoVentaMs / Config.DURACION_SEGUNDO;
		System.out.println(TEXTO_VIERON_PELICULA + vieronPelicula);
		System.out.println(TEXTO_SIN_ENTRADA + sinEntrada);
		System.out.println(TEXTO_TIEMPO_VENTA + segundosVenta / 60 + TEXTO_MINUTOS + segundosVenta % 60 + TEXTO_SEGUNDOS);
	}

}
