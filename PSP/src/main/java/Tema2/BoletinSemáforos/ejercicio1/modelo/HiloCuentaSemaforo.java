package Tema2.BoletinSemáforos.ejercicio1.modelo;

import java.util.concurrent.Semaphore;

public class HiloCuentaSemaforo extends Thread {
	
	private Semaphore semaforo;
	private Cuenta cuenta;
	private String nombreCajero;
	
	public HiloCuentaSemaforo(Semaphore semaforo, Cuenta cuenta, String nombreCajero) {
		super();
		this.semaforo = semaforo;
		this.cuenta = cuenta;
		this.nombreCajero = nombreCajero;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		try {
			semaforo.acquire();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			Thread.currentThread().interrupt();
		}
		
		try {
			cuenta.consultaDatos(nombreCajero);
		
		} finally {
	        semaforo.release();
		}
		
	}
}
