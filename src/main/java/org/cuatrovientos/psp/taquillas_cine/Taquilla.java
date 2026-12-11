package org.cuatrovientos.psp.taquillas_cine;

import java.util.ArrayList;
import java.util.concurrent.Semaphore;

public class Taquilla extends Thread{
	
		private ArrayList<Cliente> clientes;
		private Semaphore semaforo;
		private Cine cine;
		
		public Taquilla(ArrayList<Cliente> clientes,Semaphore semaforo,Cine cine) {
			this.clientes= clientes;
			this.semaforo=semaforo;
			this.cine=cine;
			
		}
		
}
