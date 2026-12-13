package org.cuatrovientos.psp.taquillas_cine;

public class Config {
	
	public static final int DURACION_SEGUNDO = 100;
	public static final int ASIENTOS = 200;
	public static final int TIEMPO_CUESTA_VENDER_ENTRADA_MINIMO = 20*DURACION_SEGUNDO;
	public static final int TIEMPO_CUESTA_VENDER_ENTRADA_MAXIMO= 30*DURACION_SEGUNDO;
	public static final int CLIENTES_POR_MINUTO_MINIMO= 10;
	public static final int TIEMPO_MINUTO =60*DURACION_SEGUNDO;
	public static final int CLIENTES_POR_MINUTO_MAXIMO =15;
	public static final int NUMERO_COLAS = 4;
	public static final int CAPACIDAD_COLA = 10;
	public static final int NUMERO_TAQUILLAS =2;
	public static final int DURACION_VENTA = 30*60*DURACION_SEGUNDO;

}
