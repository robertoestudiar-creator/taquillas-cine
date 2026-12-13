package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class Main {

	private static final String NOMBRE_CINE = "Cine";
	private static final String PELICULA = "Película";

	private static final String TEXTO_CINE = "Cine: ";
	private static final String TEXTO_PELICULA = "Película: ";
	private static final String TEXTO_VIERON_PELICULA = "Vieron la película: ";
	private static final String TEXTO_SIN_ENTRADA = "Sin entrada: ";
	private static final String TEXTO_TIEMPO_VENTA = "Tiempo de venta: ";
	private static final String TEXTO_MINUTOS = " min ";
	private static final String TEXTO_SEGUNDOS = " s";

	public static void main(String[] args) {
		ArrayList<Cliente> clientes = new ArrayList<>();
		ArrayList<Cliente> clientesDentro = new ArrayList<>();
		ArrayList<Cola> colas = crearColas();
		Semaphore semaforo = new Semaphore(1);
		Cine cine = new Cine(NOMBRE_CINE, PELICULA, clientesDentro, Config.ASIENTOS);
		GeneradorClientes generador = new GeneradorClientes(colas, semaforo);
		ArrayList<Taquilla> taquillas = crearTaquillas(clientes, semaforo, cine);
		mostrarCine(cine);
		try {
			long tiempoVentaMs = realizarVenta(cine, taquillas, generador);
			mostrarResultados(cine, generador, tiempoVentaMs);
		} catch (InterruptedException e) {
		}
	}

	private static void mostrarCine(Cine cine) {
		System.out.println(TEXTO_CINE + cine.getNombre());
		System.out.println(TEXTO_PELICULA + cine.getPelicula());
	}

	private static ArrayList<Cola> crearColas() {
		ArrayList<Cola> colas = new ArrayList<>();
		for (int i = 0; i < Config.NUMERO_COLAS; i++) {
			colas.add(new Cola(Config.CAPACIDAD_COLA));
		}
		return colas;
	}

	private static ArrayList<Taquilla> crearTaquillas(ArrayList<Cliente> clientes, Semaphore semaforo, Cine cine) {
		ArrayList<Taquilla> taquillas = new ArrayList<>();
		for (int i = 0; i < Config.NUMERO_TAQUILLAS; i++) {
			taquillas.add(new Taquilla(clientes, semaforo, cine));
		}
		return taquillas;
	}

	private static long realizarVenta(Cine cine, ArrayList<Taquilla> taquillas, GeneradorClientes generador) throws InterruptedException {
		long inicio = System.currentTimeMillis();
		empezarVenta(taquillas, generador);
		cine.esperarFin();
		long tiempoVentaMs = System.currentTimeMillis() - inicio;
		terminarVenta(taquillas, generador);
		return tiempoVentaMs;
	}

	private static void empezarVenta(ArrayList<Taquilla> taquillas, GeneradorClientes generador) {
		generador.start();
		empezarTaquillas(taquillas);
	}

	private static void empezarTaquillas(ArrayList<Taquilla> taquillas) {
		for (Taquilla taquilla : taquillas) {
			taquilla.start();
		}
	}

	private static void terminarVenta(ArrayList<Taquilla> taquillas, GeneradorClientes generador) throws InterruptedException {
		terminarGenerador(generador);
		terminarTaquillas(taquillas);
	}

	private static void terminarGenerador(GeneradorClientes generador) throws InterruptedException {
		generador.interrupt();
		generador.join();
	}

	private static void terminarTaquillas(ArrayList<Taquilla> taquillas) throws InterruptedException {
		interrumpirTaquillas(taquillas);
		esperarTaquillas(taquillas);
	}

	private static void interrumpirTaquillas(ArrayList<Taquilla> taquillas) {
		for (Taquilla taquilla : taquillas) {
			taquilla.interrupt();
		}
	}

	private static void esperarTaquillas(ArrayList<Taquilla> taquillas) throws InterruptedException {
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
