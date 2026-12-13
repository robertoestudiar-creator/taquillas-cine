package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.Semaphore;

public class Taquilla extends Thread{
	
		private static final Random rnd= new Random();
		private ArrayList<Cliente> clientes;
		private Semaphore semaforo;
		private Cine cine;
		
		public Taquilla(ArrayList<Cliente> clientes,Semaphore semaforo,Cine cine) {
			this.clientes= clientes;
			this.semaforo=semaforo;
			this.cine=cine;
			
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
}
